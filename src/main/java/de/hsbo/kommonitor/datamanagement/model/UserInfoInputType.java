package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * UserInfoInputType
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class UserInfoInputType implements Serializable {

  private static final long serialVersionUID = 1L;

  private @Nullable List<String> georesourceFavourites = new ArrayList<>();

  private @Nullable List<String> indicatorFavourites = new ArrayList<>();

  private @Nullable List<String> georesourceTopicFavourites = new ArrayList<>();

  private @Nullable List<String> indicatorTopicFavourites = new ArrayList<>();

  private @Nullable List<String> webServiceFavourites = new ArrayList<>();

  public UserInfoInputType georesourceFavourites(@Nullable List<String> georesourceFavourites) {
    this.georesourceFavourites = georesourceFavourites;
    return this;
  }

  public UserInfoInputType addGeoresourceFavouritesItem(String georesourceFavouritesItem) {
    if (this.georesourceFavourites == null) {
      this.georesourceFavourites = new ArrayList<>();
    }
    this.georesourceFavourites.add(georesourceFavouritesItem);
    return this;
  }

  /**
   * list of georesource user favourites
   * @return georesourceFavourites
   */
  
  @Schema(name = "georesourceFavourites", example = "[\"0c0d17bb-0001-4a56-9abc-000000000001\"]", description = "list of georesource user favourites", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("georesourceFavourites")
  public @Nullable List<String> getGeoresourceFavourites() {
    return georesourceFavourites;
  }

  @JsonProperty("georesourceFavourites")
  public void setGeoresourceFavourites(@Nullable List<String> georesourceFavourites) {
    this.georesourceFavourites = georesourceFavourites;
  }

  public UserInfoInputType indicatorFavourites(@Nullable List<String> indicatorFavourites) {
    this.indicatorFavourites = indicatorFavourites;
    return this;
  }

  public UserInfoInputType addIndicatorFavouritesItem(String indicatorFavouritesItem) {
    if (this.indicatorFavourites == null) {
      this.indicatorFavourites = new ArrayList<>();
    }
    this.indicatorFavourites.add(indicatorFavouritesItem);
    return this;
  }

  /**
   * list of indicator user favourites
   * @return indicatorFavourites
   */
  
  @Schema(name = "indicatorFavourites", example = "[\"1d2e3f40-0001-4a5b-8c9d-000000000001\"]", description = "list of indicator user favourites", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicatorFavourites")
  public @Nullable List<String> getIndicatorFavourites() {
    return indicatorFavourites;
  }

  @JsonProperty("indicatorFavourites")
  public void setIndicatorFavourites(@Nullable List<String> indicatorFavourites) {
    this.indicatorFavourites = indicatorFavourites;
  }

  public UserInfoInputType georesourceTopicFavourites(@Nullable List<String> georesourceTopicFavourites) {
    this.georesourceTopicFavourites = georesourceTopicFavourites;
    return this;
  }

  public UserInfoInputType addGeoresourceTopicFavouritesItem(String georesourceTopicFavouritesItem) {
    if (this.georesourceTopicFavourites == null) {
      this.georesourceTopicFavourites = new ArrayList<>();
    }
    this.georesourceTopicFavourites.add(georesourceTopicFavouritesItem);
    return this;
  }

  /**
   * list of georesource topic user favourites
   * @return georesourceTopicFavourites
   */
  
  @Schema(name = "georesourceTopicFavourites", example = "[\"t-administrative-boundaries\"]", description = "list of georesource topic user favourites", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("georesourceTopicFavourites")
  public @Nullable List<String> getGeoresourceTopicFavourites() {
    return georesourceTopicFavourites;
  }

  @JsonProperty("georesourceTopicFavourites")
  public void setGeoresourceTopicFavourites(@Nullable List<String> georesourceTopicFavourites) {
    this.georesourceTopicFavourites = georesourceTopicFavourites;
  }

  public UserInfoInputType indicatorTopicFavourites(@Nullable List<String> indicatorTopicFavourites) {
    this.indicatorTopicFavourites = indicatorTopicFavourites;
    return this;
  }

  public UserInfoInputType addIndicatorTopicFavouritesItem(String indicatorTopicFavouritesItem) {
    if (this.indicatorTopicFavourites == null) {
      this.indicatorTopicFavourites = new ArrayList<>();
    }
    this.indicatorTopicFavourites.add(indicatorTopicFavouritesItem);
    return this;
  }

  /**
   * list of indicator topic user favourites
   * @return indicatorTopicFavourites
   */
  
  @Schema(name = "indicatorTopicFavourites", example = "[\"t-demography\"]", description = "list of indicator topic user favourites", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicatorTopicFavourites")
  public @Nullable List<String> getIndicatorTopicFavourites() {
    return indicatorTopicFavourites;
  }

  @JsonProperty("indicatorTopicFavourites")
  public void setIndicatorTopicFavourites(@Nullable List<String> indicatorTopicFavourites) {
    this.indicatorTopicFavourites = indicatorTopicFavourites;
  }

  public UserInfoInputType webServiceFavourites(@Nullable List<String> webServiceFavourites) {
    this.webServiceFavourites = webServiceFavourites;
    return this;
  }

  public UserInfoInputType addWebServiceFavouritesItem(String webServiceFavouritesItem) {
    if (this.webServiceFavourites == null) {
      this.webServiceFavourites = new ArrayList<>();
    }
    this.webServiceFavourites.add(webServiceFavouritesItem);
    return this;
  }

  /**
   * list of web service user favourites
   * @return webServiceFavourites
   */
  
  @Schema(name = "webServiceFavourites", example = "[\"ws-0001-0001-0001\"]", description = "list of web service user favourites", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("webServiceFavourites")
  public @Nullable List<String> getWebServiceFavourites() {
    return webServiceFavourites;
  }

  @JsonProperty("webServiceFavourites")
  public void setWebServiceFavourites(@Nullable List<String> webServiceFavourites) {
    this.webServiceFavourites = webServiceFavourites;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserInfoInputType userInfoInputType = (UserInfoInputType) o;
    return Objects.equals(this.georesourceFavourites, userInfoInputType.georesourceFavourites) &&
        Objects.equals(this.indicatorFavourites, userInfoInputType.indicatorFavourites) &&
        Objects.equals(this.georesourceTopicFavourites, userInfoInputType.georesourceTopicFavourites) &&
        Objects.equals(this.indicatorTopicFavourites, userInfoInputType.indicatorTopicFavourites) &&
        Objects.equals(this.webServiceFavourites, userInfoInputType.webServiceFavourites);
  }

  @Override
  public int hashCode() {
    return Objects.hash(georesourceFavourites, indicatorFavourites, georesourceTopicFavourites, indicatorTopicFavourites, webServiceFavourites);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserInfoInputType {\n");
    sb.append("    georesourceFavourites: ").append(toIndentedString(georesourceFavourites)).append("\n");
    sb.append("    indicatorFavourites: ").append(toIndentedString(indicatorFavourites)).append("\n");
    sb.append("    georesourceTopicFavourites: ").append(toIndentedString(georesourceTopicFavourites)).append("\n");
    sb.append("    indicatorTopicFavourites: ").append(toIndentedString(indicatorTopicFavourites)).append("\n");
    sb.append("    webServiceFavourites: ").append(toIndentedString(webServiceFavourites)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

