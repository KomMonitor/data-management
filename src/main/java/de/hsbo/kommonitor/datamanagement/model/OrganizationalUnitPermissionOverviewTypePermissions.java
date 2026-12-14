package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import de.hsbo.kommonitor.datamanagement.model.OrganizationalUnitPermissionOverviewElementType;
import de.hsbo.kommonitor.datamanagement.model.OrganizationalUnitPermissionOverviewSpatialUnitElementType;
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
 * OrganizationalUnitPermissionOverviewTypePermissions
 */

@JsonTypeName("OrganizationalUnitPermissionOverviewType_permissions")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class OrganizationalUnitPermissionOverviewTypePermissions implements Serializable {

  private static final long serialVersionUID = 1L;

  private @Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> georesources = new ArrayList<>();

  private @Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> spatialunits = new ArrayList<>();

  private @Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> indicators = new ArrayList<>();

  private @Nullable List<@Valid OrganizationalUnitPermissionOverviewSpatialUnitElementType> indicatorspatialunits = new ArrayList<>();

  public OrganizationalUnitPermissionOverviewTypePermissions georesources(@Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> georesources) {
    this.georesources = georesources;
    return this;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions addGeoresourcesItem(OrganizationalUnitPermissionOverviewElementType georesourcesItem) {
    if (this.georesources == null) {
      this.georesources = new ArrayList<>();
    }
    this.georesources.add(georesourcesItem);
    return this;
  }

  /**
   * Get georesources
   * @return georesources
   */
  
  @Schema(name = "georesources", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("georesources")
  public @Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> getGeoresources() {
    return georesources;
  }

  @JsonProperty("georesources")
  public void setGeoresources(@Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> georesources) {
    this.georesources = georesources;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions spatialunits(@Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> spatialunits) {
    this.spatialunits = spatialunits;
    return this;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions addSpatialunitsItem(OrganizationalUnitPermissionOverviewElementType spatialunitsItem) {
    if (this.spatialunits == null) {
      this.spatialunits = new ArrayList<>();
    }
    this.spatialunits.add(spatialunitsItem);
    return this;
  }

  /**
   * Get spatialunits
   * @return spatialunits
   */
  
  @Schema(name = "spatialunits", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("spatialunits")
  public @Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> getSpatialunits() {
    return spatialunits;
  }

  @JsonProperty("spatialunits")
  public void setSpatialunits(@Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> spatialunits) {
    this.spatialunits = spatialunits;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions indicators(@Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> indicators) {
    this.indicators = indicators;
    return this;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions addIndicatorsItem(OrganizationalUnitPermissionOverviewElementType indicatorsItem) {
    if (this.indicators == null) {
      this.indicators = new ArrayList<>();
    }
    this.indicators.add(indicatorsItem);
    return this;
  }

  /**
   * Get indicators
   * @return indicators
   */
  
  @Schema(name = "indicators", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicators")
  public @Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> getIndicators() {
    return indicators;
  }

  @JsonProperty("indicators")
  public void setIndicators(@Nullable List<@Valid OrganizationalUnitPermissionOverviewElementType> indicators) {
    this.indicators = indicators;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions indicatorspatialunits(@Nullable List<@Valid OrganizationalUnitPermissionOverviewSpatialUnitElementType> indicatorspatialunits) {
    this.indicatorspatialunits = indicatorspatialunits;
    return this;
  }

  public OrganizationalUnitPermissionOverviewTypePermissions addIndicatorspatialunitsItem(OrganizationalUnitPermissionOverviewSpatialUnitElementType indicatorspatialunitsItem) {
    if (this.indicatorspatialunits == null) {
      this.indicatorspatialunits = new ArrayList<>();
    }
    this.indicatorspatialunits.add(indicatorspatialunitsItem);
    return this;
  }

  /**
   * Get indicatorspatialunits
   * @return indicatorspatialunits
   */
  
  @Schema(name = "indicatorspatialunits", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicatorspatialunits")
  public @Nullable List<@Valid OrganizationalUnitPermissionOverviewSpatialUnitElementType> getIndicatorspatialunits() {
    return indicatorspatialunits;
  }

  @JsonProperty("indicatorspatialunits")
  public void setIndicatorspatialunits(@Nullable List<@Valid OrganizationalUnitPermissionOverviewSpatialUnitElementType> indicatorspatialunits) {
    this.indicatorspatialunits = indicatorspatialunits;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrganizationalUnitPermissionOverviewTypePermissions organizationalUnitPermissionOverviewTypePermissions = (OrganizationalUnitPermissionOverviewTypePermissions) o;
    return Objects.equals(this.georesources, organizationalUnitPermissionOverviewTypePermissions.georesources) &&
        Objects.equals(this.spatialunits, organizationalUnitPermissionOverviewTypePermissions.spatialunits) &&
        Objects.equals(this.indicators, organizationalUnitPermissionOverviewTypePermissions.indicators) &&
        Objects.equals(this.indicatorspatialunits, organizationalUnitPermissionOverviewTypePermissions.indicatorspatialunits);
  }

  @Override
  public int hashCode() {
    return Objects.hash(georesources, spatialunits, indicators, indicatorspatialunits);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrganizationalUnitPermissionOverviewTypePermissions {\n");
    sb.append("    georesources: ").append(toIndentedString(georesources)).append("\n");
    sb.append("    spatialunits: ").append(toIndentedString(spatialunits)).append("\n");
    sb.append("    indicators: ").append(toIndentedString(indicators)).append("\n");
    sb.append("    indicatorspatialunits: ").append(toIndentedString(indicatorspatialunits)).append("\n");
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

