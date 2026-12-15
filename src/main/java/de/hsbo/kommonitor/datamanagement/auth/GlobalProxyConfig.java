package de.hsbo.kommonitor.datamanagement.auth;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.SystemDefaultRoutePlanner;
import org.jboss.resteasy.client.jaxrs.ClientHttpEngine;
import org.jboss.resteasy.client.jaxrs.ResteasyClient;
import org.jboss.resteasy.client.jaxrs.engines.ApacheHttpClient43Engine;
import org.jboss.resteasy.client.jaxrs.internal.ResteasyClientBuilderImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtIssuerValidator;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;

import jakarta.annotation.PostConstruct;

@Configuration
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalProxyConfig {

    private static final Logger log = LoggerFactory.getLogger(GlobalProxyConfig.class);

    /**
     * Fail-fast timeouts for the JWKS key retrieval. Without them a slow or unreachable
     * Keycloak makes every authenticated request block for the full OS TCP timeout.
     */
    private static final Duration JWKS_CONNECT_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration JWKS_READ_TIMEOUT = Duration.ofSeconds(5);

    @Value("${proxy.host:#{null}}")
    private String proxyHost;

    @Value("${proxy.port:#{null}}")
    private Integer proxyPort;

    @Value("${proxy.user:#{null}}")
    private String proxyUser;

    @Value("${proxy.password:#{null}}")
    private String proxyPassword;
    
    @Value("${spring.security.oauth2.resourceserver.jwt.jwk-set-uri:#{null}}")
    private String jwkSetUri;
    
    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri:#{null}}")
    private String issuerUri;
    
    private Set<Pattern> nonProxyPatterns;

    private boolean isProxyConfigured() {
        return proxyHost != null && !proxyHost.trim().isEmpty() && proxyPort != null && proxyPort > 0;
    }

    private boolean hasProxyCredentials() {
        return proxyUser != null && !proxyUser.trim().isEmpty();
    }

    private void validateProxyConfig() {
        boolean hasHost = proxyHost != null && !proxyHost.trim().isEmpty();
        boolean hasPort = proxyPort != null && proxyPort > 0;
        boolean hasUser = proxyUser != null && !proxyUser.trim().isEmpty();
        boolean hasPass = proxyPassword != null && !proxyPassword.trim().isEmpty();

        // Fail-fast: a half-set host/port pair would otherwise silently disable the proxy. Abort startup instead.
        if (hasHost != hasPort) {
            throw new IllegalStateException(String.format(
                    "Incomplete proxy configuration: 'proxy.host' and 'proxy.port' must be set together (host=%s, port=%s).",
                    proxyHost, proxyPort));
        }

        // Fail-fast: a half-set credential pair leads to 407 Proxy Authentication errors at runtime.
        if (hasUser != hasPass) {
            throw new IllegalStateException(String.format(
                    "Incomplete proxy credentials: 'proxy.user' and 'proxy.password' must be set together, " +
                    "or neither (user=%s, password=%s).",
                    hasUser ? proxyUser : "MISSING", hasPass ? "********" : "MISSING"));
        }
    }
    
    @PostConstruct
    public void init() {

        // Clean proxy host
        if (proxyHost != null) {
            proxyHost = proxyHost.replace("http://", "").replace("https://", "").replace("/", "");
        }
        // Check for completeness
        validateProxyConfig();
        // Merge hosts then setup system properties
        setupSystemProperties();
        // Generate proxy patterns
        setupNonProxyPatterns();
        // Force global routing via default proxy selector
        setupGlobalProxySelector();
    }
    
    private void setupSystemProperties() {
        if (isProxyConfigured()) {
            log.info("Initializing global JVM proxy settings: {}:{}", proxyHost, proxyPort);
            
            String existingHosts = System.getProperty("http.nonProxyHosts");
            Set<String> hosts = new HashSet<>(Arrays.asList(
                "localhost", "127.0.0.1", "host.docker.internal"
            ));

            if (existingHosts != null && !existingHosts.isEmpty()) {
                Arrays.stream(existingHosts.split("\\|"))
                      .map(String::trim)
                      .filter(s -> !s.isEmpty())
                      .forEach(hosts::add);
            }

            String combinedHosts = String.join("|", hosts);
            System.setProperty("http.nonProxyHosts", combinedHosts);
            System.setProperty("https.nonProxyHosts", combinedHosts);
        	
            System.setProperty("jdk.http.auth.tunneling.disabledSchemes", "");
            System.setProperty("http.proxyHost", proxyHost);
            System.setProperty("http.proxyPort", String.valueOf(proxyPort));
            System.setProperty("https.proxyHost", proxyHost);
            System.setProperty("https.proxyPort", String.valueOf(proxyPort));
            
            if (hasProxyCredentials()) {
                Authenticator.setDefault(new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        // Explizite Prüfung: Nur für Proxies!
                        if (getRequestorType() == RequestorType.PROXY) {
                            return new PasswordAuthentication(proxyUser, proxyPassword.toCharArray());
                        }
                        return null; 
                    }
                });
            }
        }
    }

    private void setupNonProxyPatterns() {
    	if (isProxyConfigured()) {
    		String systemNonProxy = System.getProperty("http.nonProxyHosts", "");
            this.nonProxyPatterns = Arrays.stream(systemNonProxy.split("\\|"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(host -> host.replace(".", "\\.").replace("*", ".*"))
                    .map(regex -> Pattern.compile("^" + regex + "$", Pattern.CASE_INSENSITIVE))
                    .collect(Collectors.toSet());
                    
            log.info("Initialized Proxy Bypass for hosts: {}", systemNonProxy);
    	}
        
    }
    
    private boolean isInternal(String host) {
        if (host == null || host.isEmpty()) return false;

        // Check pattern matching for host
        return nonProxyPatterns.stream().anyMatch(pattern -> pattern.matcher(host).matches());
    }
    
    private void setupGlobalProxySelector() {
        if (isProxyConfigured()) {
            log.info("Registering Global ProxySelector for the JVM to enforce routing rules.");
            ProxySelector.setDefault(new ProxySelector() {
                @Override
                public List<Proxy> select(URI uri) {
                    String host = uri.getHost();
                    if (host.equals(proxyHost) || isInternal(host)) {
                        log.debug("Global Route: Bypassing proxy for internal host {}", host);
                        return List.of(Proxy.NO_PROXY);
                    }
                    log.debug("Global Route: Proxying request to external host {}", host);
                    return List.of(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyHost, proxyPort)));
                }

                @Override
                public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
                    log.error("Global Route: Proxy connection failed for URI: {}", uri, ioe);
                }
            });
        }
    }
    
    @Bean
    public JwtDecoder jwtDecoder() {
    	NimbusJwtDecoder jwtDecoder = null;

        // Create base decoder with jwk-set-uri
        if (isProxyConfigured()) {
            log.info("Configuring JwtDecoder to use Proxy {}:{}", proxyHost, proxyPort);
            
            HttpClient.Builder httpClientBuilder = HttpClient.newBuilder()
                    .connectTimeout(JWKS_CONNECT_TIMEOUT)
                    .proxy(ProxySelector.of(new InetSocketAddress(proxyHost, proxyPort)));

            if (hasProxyCredentials()) {
                log.info("Proxy authentication enabled for user: {}", proxyUser);
                httpClientBuilder.authenticator(new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(proxyUser, proxyPassword.toCharArray());
                    }
                });
            }

            JdkClientHttpRequestFactory requestFactory = timedJwksRequestFactory(httpClientBuilder.build());

            jwtDecoder = NimbusJwtDecoder.withJwkSetUri(jwkSetUri)
                    .restOperations(jwkSetRestOperations(requestFactory))
                    .build();
        }
        else {
        	log.info("No proxy configured for JwtDecoder. Using direct connection to {}", jwkSetUri);

            // Honour any JVM-level default proxy (system properties / default selector) while
            // still enforcing the fail-fast connect/read timeouts the default RestTemplate lacks.
            HttpClient httpClient = HttpClient.newBuilder()
                    .connectTimeout(JWKS_CONNECT_TIMEOUT)
                    .proxy(ProxySelector.getDefault())
                    .build();

            JdkClientHttpRequestFactory requestFactory = timedJwksRequestFactory(httpClient);

            jwtDecoder = NimbusJwtDecoder.withJwkSetUri(jwkSetUri)
                    .restOperations(jwkSetRestOperations(requestFactory))
                    .build();
        }

        // Prepare token validators
        OAuth2TokenValidator<Jwt> defaultValidator = JwtValidators.createDefault();

        if (issuerUri != null && !issuerUri.isEmpty()) {
            log.info("Adding optional Issuer validation for URI: {}", issuerUri);

            // combined validator
            OAuth2TokenValidator<Jwt> issuerValidator = new JwtIssuerValidator(issuerUri);
            OAuth2TokenValidator<Jwt> combinedValidator = new DelegatingOAuth2TokenValidator<>(defaultValidator, issuerValidator);
            
            jwtDecoder.setJwtValidator(combinedValidator);
        } else {
            log.warn("No issuer-uri provided. JWT issuer validation is DISABLED!");
            jwtDecoder.setJwtValidator(defaultValidator);
        }
        
        return jwtDecoder;
    }

    /**
     * Creates the {@link RestOperations} used by the {@link NimbusJwtDecoder} to fetch the JWK set.
     * <p>
     * Spring Security's {@code JwkSetUriJwtDecoderBuilder} only accepts {@link RestOperations}, which is
     * implemented by {@link RestTemplate} only. As long as Spring Security does not offer a
     * {@link RestClient} based alternative, the deprecated {@link RestTemplate} is still required here.
     */
    @SuppressWarnings("removal")
    private static RestOperations jwkSetRestOperations(JdkClientHttpRequestFactory requestFactory) {
        return new RestTemplate(requestFactory);
    }

    /**
     * Wraps an {@link HttpClient} in a request factory that enforces the JWKS read timeout.
     * The connect timeout is configured on the {@link HttpClient} itself by the caller.
     */
    private static JdkClientHttpRequestFactory timedJwksRequestFactory(HttpClient httpClient) {
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(JWKS_READ_TIMEOUT);
        return requestFactory;
    }

    /**
     * CLEAN CODE: Single Source of Truth for underlying network behavior.
     * Generates a native Java HttpClient with global proxy and bypass rules.
     */
    private HttpClient buildSharedHttpClient(String loggingContext) {
        HttpClient.Builder httpClientBuilder = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10));

        if (isProxyConfigured()) {
            log.info("{}: Proxy configuration detected ({}:{}).", loggingContext, proxyHost, proxyPort);
            httpClientBuilder.proxy(new ProxySelector() {
                @Override
                public List<Proxy> select(URI uri) {
                    if (uri.getHost().equals(proxyHost) || isInternal(uri.getHost())) {
                        log.debug("Internal request to {} - bypassing proxy.", uri.getHost());
                        return List.of(Proxy.NO_PROXY);
                    }
                    return List.of(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyHost, proxyPort)));
                }

                @Override
                public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
                    log.error("Connection to proxy {}:{} failed for URI: {}", proxyHost, proxyPort, uri, ioe);
                }
            });
        } else {
            log.info("{}: No proxy configured (direct connection).", loggingContext);
        }

        return httpClientBuilder.build();
    }
    
    @Bean
    @Primary
    public RestClient restClient(RestClient.Builder builder) {
        // Reuse the core HttpClient definition
        HttpClient httpClient = buildSharedHttpClient("RestClient");
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);

        return builder
                .requestFactory(requestFactory)
                .requestInterceptor((request, body, execution) -> {
                    String host = request.getURI().getHost();

                    // A) Bearer Token Propagation
                    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                    if (auth instanceof JwtAuthenticationToken jwt) {
                        request.getHeaders().setBearerAuth(jwt.getToken().getTokenValue());
                        log.debug("Propagated Bearer Token to host: {}", host);
                    }

                    // B) Proxy-Auth Header
                    if (isProxyConfigured() && !isInternal(host) && hasProxyCredentials()) {
                        request.getHeaders().set("Proxy-Authorization", buildProxyAuthHeader());
                        log.debug("Added Proxy-Authorization header for external host: {}", host);
                    }

                    return execution.execute(request, body);
                })
                .build();
    }
    
    @Bean
    public ResteasyClient resteasyClient() {
        log.info("Initializing RESTEasy Client with isolated Apache HttpClient for clean Proxy Routing");

        ResteasyClientBuilderImpl builder = new ResteasyClientBuilderImpl();

        if (isProxyConfigured()) {
            // 1. RoutePlanner nutzt den globalen ProxySelector (deine isInternal Logik greift!)
            SystemDefaultRoutePlanner routePlanner = new SystemDefaultRoutePlanner(ProxySelector.getDefault());

            var clientBuilder = HttpClients.custom().setRoutePlanner(routePlanner);

            // 2. CredentialsProvider kümmert sich automatisch um den 407 HTTPS-Tunnel Fehler!
            if (hasProxyCredentials()) {
                CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
                credentialsProvider.setCredentials(
                        AuthScope.ANY,
                        new UsernamePasswordCredentials(proxyUser, proxyPassword)
                );
                clientBuilder.setDefaultCredentialsProvider(credentialsProvider);
                log.debug("Apache HttpClient configured with Proxy Credentials");
            }

            // 3. Apache Client isoliert aufbauen und in RESTEasy einklinken
            CloseableHttpClient apacheHttpClient = clientBuilder.build();
            builder.httpEngine(apacheHttpClientEngine(apacheHttpClient));
            
            log.info("RESTEasy Client successfully configured with ApacheHttpClient43Engine");
        }

        // Keycloak Provider registrieren
        builder.register(new KeycloakRestClientProvider(), 1000);

        // HINWEIS: Der manuelle ClientRequestFilter für "Proxy-Authorization" 
        // wird hier absichtlich weggelassen, da Apache das nun nativ übernimmt!

        return builder.build();
    }

    /**
     * Wraps the proxy-aware Apache HttpClient into a RESTEasy {@link ClientHttpEngine}.
     * <p>
     * RESTEasy deprecates all Apache HttpClient 4 based engines for removal, but does not offer a successor
     * yet: the only non-deprecated engine ({@code URLConnectionEngine}) ignores the JVM default
     * {@link ProxySelector} and would therefore break the internal/external routing, and an unconfigured
     * client builder falls back to the same deprecated engine anyway. Keep this until RESTEasy ships a
     * replacement engine (see {@code org.jboss.resteasy.client.jaxrs.engine.ClientHttpEngineFactory}).
     */
    @SuppressWarnings("removal")
    private static ClientHttpEngine apacheHttpClientEngine(CloseableHttpClient apacheHttpClient) {
        return new ApacheHttpClient43Engine(apacheHttpClient);
    }

    private String buildProxyAuthHeader() {
        String authStr = proxyUser + ":" + (proxyPassword != null ? proxyPassword : "");
        return "Basic " + Base64.getEncoder().encodeToString(authStr.getBytes());
    }

}