package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import de.hsbo.kommonitor.datamanagement.model.OrganizationalUnitPermissionInputElementType;
import de.hsbo.kommonitor.datamanagement.model.OrganizationalUnitPermissionInputSpatialUnitElementType;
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
 * OrganizationalUnitPermissionInputTypePermissions
 */

@JsonTypeName("OrganizationalUnitPermissionInputType_permissions")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class OrganizationalUnitPermissionInputTypePermissions implements Serializable {

  private static final long serialVersionUID = 1L;

  private @Nullable List<@Valid OrganizationalUnitPermissionInputElementType> georesources = new ArrayList<>();

  private @Nullable List<@Valid OrganizationalUnitPermissionInputElementType> spatialunits = new ArrayList<>();

  private @Nullable List<@Valid OrganizationalUnitPermissionInputElementType> indicators = new ArrayList<>();

  private @Nullable List<@Valid OrganizationalUnitPermissionInputSpatialUnitElementType> indicatorspatialunits = new ArrayList<>();

  public OrganizationalUnitPermissionInputTypePermissions georesources(@Nullable List<@Valid OrganizationalUnitPermissionInputElementType> georesources) {
    this.georesources = georesources;
    return this;
  }

  public OrganizationalUnitPermissionInputTypePermissions addGeoresourcesItem(OrganizationalUnitPermissionInputElementType georesourcesItem) {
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
  public @Nullable List<@Valid OrganizationalUnitPermissionInputElementType> getGeoresources() {
    return georesources;
  }

  @JsonProperty("georesources")
  public void setGeoresources(@Nullable List<@Valid OrganizationalUnitPermissionInputElementType> georesources) {
    this.georesources = georesources;
  }

  public OrganizationalUnitPermissionInputTypePermissions spatialunits(@Nullable List<@Valid OrganizationalUnitPermissionInputElementType> spatialunits) {
    this.spatialunits = spatialunits;
    return this;
  }

  public OrganizationalUnitPermissionInputTypePermissions addSpatialunitsItem(OrganizationalUnitPermissionInputElementType spatialunitsItem) {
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
  public @Nullable List<@Valid OrganizationalUnitPermissionInputElementType> getSpatialunits() {
    return spatialunits;
  }

  @JsonProperty("spatialunits")
  public void setSpatialunits(@Nullable List<@Valid OrganizationalUnitPermissionInputElementType> spatialunits) {
    this.spatialunits = spatialunits;
  }

  public OrganizationalUnitPermissionInputTypePermissions indicators(@Nullable List<@Valid OrganizationalUnitPermissionInputElementType> indicators) {
    this.indicators = indicators;
    return this;
  }

  public OrganizationalUnitPermissionInputTypePermissions addIndicatorsItem(OrganizationalUnitPermissionInputElementType indicatorsItem) {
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
  public @Nullable List<@Valid OrganizationalUnitPermissionInputElementType> getIndicators() {
    return indicators;
  }

  @JsonProperty("indicators")
  public void setIndicators(@Nullable List<@Valid OrganizationalUnitPermissionInputElementType> indicators) {
    this.indicators = indicators;
  }

  public OrganizationalUnitPermissionInputTypePermissions indicatorspatialunits(@Nullable List<@Valid OrganizationalUnitPermissionInputSpatialUnitElementType> indicatorspatialunits) {
    this.indicatorspatialunits = indicatorspatialunits;
    return this;
  }

  public OrganizationalUnitPermissionInputTypePermissions addIndicatorspatialunitsItem(OrganizationalUnitPermissionInputSpatialUnitElementType indicatorspatialunitsItem) {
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
  public @Nullable List<@Valid OrganizationalUnitPermissionInputSpatialUnitElementType> getIndicatorspatialunits() {
    return indicatorspatialunits;
  }

  @JsonProperty("indicatorspatialunits")
  public void setIndicatorspatialunits(@Nullable List<@Valid OrganizationalUnitPermissionInputSpatialUnitElementType> indicatorspatialunits) {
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
    OrganizationalUnitPermissionInputTypePermissions organizationalUnitPermissionInputTypePermissions = (OrganizationalUnitPermissionInputTypePermissions) o;
    return Objects.equals(this.georesources, organizationalUnitPermissionInputTypePermissions.georesources) &&
        Objects.equals(this.spatialunits, organizationalUnitPermissionInputTypePermissions.spatialunits) &&
        Objects.equals(this.indicators, organizationalUnitPermissionInputTypePermissions.indicators) &&
        Objects.equals(this.indicatorspatialunits, organizationalUnitPermissionInputTypePermissions.indicatorspatialunits);
  }

  @Override
  public int hashCode() {
    return Objects.hash(georesources, spatialunits, indicators, indicatorspatialunits);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrganizationalUnitPermissionInputTypePermissions {\n");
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

