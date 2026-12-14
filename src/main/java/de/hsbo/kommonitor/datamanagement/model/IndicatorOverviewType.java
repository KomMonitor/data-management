package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import de.hsbo.kommonitor.datamanagement.model.AbstractClassificationMappingType;
import de.hsbo.kommonitor.datamanagement.model.CommonMetadataType;
import de.hsbo.kommonitor.datamanagement.model.CreationTypeEnum;
import de.hsbo.kommonitor.datamanagement.model.GeoresourceReferenceType;
import de.hsbo.kommonitor.datamanagement.model.IndicatorReferenceType;
import de.hsbo.kommonitor.datamanagement.model.IndicatorSpatialUnitJoinItem;
import de.hsbo.kommonitor.datamanagement.model.IndicatorTypeEnum;
import de.hsbo.kommonitor.datamanagement.model.OgcServicesType;
import de.hsbo.kommonitor.datamanagement.model.PermissionLevelType;
import de.hsbo.kommonitor.datamanagement.model.RegionalReferenceValueType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * IndicatorOverviewType
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class IndicatorOverviewType implements Serializable {

  private static final long serialVersionUID = 1L;

  private @Nullable String abbreviation;

  private @Nullable List<String> permissions = new ArrayList<>();

  private List<String> applicableDates = new ArrayList<>();

  private List<@Valid IndicatorSpatialUnitJoinItem> applicableSpatialUnits = new ArrayList<>();

  private @Nullable String characteristicValue;

  private CreationTypeEnum creationType;

  private @Nullable AbstractClassificationMappingType defaultClassificationMapping;

  private List<@Valid RegionalReferenceValueType> regionalReferenceValues = new ArrayList<>();

  private @Nullable BigDecimal displayOrder;

  private String indicatorId;

  private String indicatorName;

  private @Nullable IndicatorTypeEnum indicatorType;

  private String interpretation;

  private Boolean isHeadlineIndicator;

  private @Nullable String lowestSpatialUnitForComputation;

  private CommonMetadataType metadata;

  private @Nullable List<@Valid OgcServicesType> ogcServices = new ArrayList<>();

  private String ownerId;

  private @Nullable String processDescription;

  private @Nullable Integer precision;

  private @Nullable String referenceDateNote;

  private @Nullable List<@Valid GeoresourceReferenceType> referencedGeoresources = new ArrayList<>();

  private @Nullable List<@Valid IndicatorReferenceType> referencedIndicators = new ArrayList<>();

  private List<String> tags = new ArrayList<>();

  private String topicReference;

  private String unit;

  private @Nullable List<PermissionLevelType> userPermissions = new ArrayList<>();

  private Boolean isPublic;

  public IndicatorOverviewType() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public IndicatorOverviewType(List<String> applicableDates, List<@Valid IndicatorSpatialUnitJoinItem> applicableSpatialUnits, CreationTypeEnum creationType, List<@Valid RegionalReferenceValueType> regionalReferenceValues, String indicatorId, String indicatorName, String interpretation, Boolean isHeadlineIndicator, CommonMetadataType metadata, String ownerId, List<String> tags, String topicReference, String unit, Boolean isPublic) {
    this.applicableDates = applicableDates;
    this.applicableSpatialUnits = applicableSpatialUnits;
    this.creationType = creationType;
    this.regionalReferenceValues = regionalReferenceValues;
    this.indicatorId = indicatorId;
    this.indicatorName = indicatorName;
    this.interpretation = interpretation;
    this.isHeadlineIndicator = isHeadlineIndicator;
    this.metadata = metadata;
    this.ownerId = ownerId;
    this.tags = tags;
    this.topicReference = topicReference;
    this.unit = unit;
    this.isPublic = isPublic;
  }

  public IndicatorOverviewType abbreviation(@Nullable String abbreviation) {
    this.abbreviation = abbreviation;
    return this;
  }

  /**
   * abbreviated mark of the indicator
   * @return abbreviation
   */
  
  @Schema(name = "abbreviation", description = "abbreviated mark of the indicator", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("abbreviation")
  public @Nullable String getAbbreviation() {
    return abbreviation;
  }

  @JsonProperty("abbreviation")
  public void setAbbreviation(@Nullable String abbreviation) {
    this.abbreviation = abbreviation;
  }

  public IndicatorOverviewType permissions(@Nullable List<String> permissions) {
    this.permissions = permissions;
    return this;
  }

  public IndicatorOverviewType addPermissionsItem(String permissionsItem) {
    if (this.permissions == null) {
      this.permissions = new ArrayList<>();
    }
    this.permissions.add(permissionsItem);
    return this;
  }

  /**
   * list of permissions on this entity
   * @return permissions
   */
  
  @Schema(name = "permissions", description = "list of permissions on this entity", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("permissions")
  public @Nullable List<String> getPermissions() {
    return permissions;
  }

  @JsonProperty("permissions")
  public void setPermissions(@Nullable List<String> permissions) {
    this.permissions = permissions;
  }

  public IndicatorOverviewType applicableDates(List<String> applicableDates) {
    this.applicableDates = applicableDates;
    return this;
  }

  public IndicatorOverviewType addApplicableDatesItem(String applicableDatesItem) {
    if (this.applicableDates == null) {
      this.applicableDates = new ArrayList<>();
    }
    this.applicableDates.add(applicableDatesItem);
    return this;
  }

  /**
   * array of applicable dates (year and month and day as YEAR-MONTH-DAY) according to ISO 8601 (e.g. 2018-01-30)
   * @return applicableDates
   */
  @NotNull 
  @Schema(name = "applicableDates", description = "array of applicable dates (year and month and day as YEAR-MONTH-DAY) according to ISO 8601 (e.g. 2018-01-30)", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("applicableDates")
  public List<String> getApplicableDates() {
    return applicableDates;
  }

  @JsonProperty("applicableDates")
  public void setApplicableDates(List<String> applicableDates) {
    this.applicableDates = applicableDates;
  }

  public IndicatorOverviewType applicableSpatialUnits(List<@Valid IndicatorSpatialUnitJoinItem> applicableSpatialUnits) {
    this.applicableSpatialUnits = applicableSpatialUnits;
    return this;
  }

  public IndicatorOverviewType addApplicableSpatialUnitsItem(IndicatorSpatialUnitJoinItem applicableSpatialUnitsItem) {
    if (this.applicableSpatialUnits == null) {
      this.applicableSpatialUnits = new ArrayList<>();
    }
    this.applicableSpatialUnits.add(applicableSpatialUnitsItem);
    return this;
  }

  /**
   * array of spatial unit levels for which the dataset is applicable
   * @return applicableSpatialUnits
   */
  @NotNull 
  @Schema(name = "applicableSpatialUnits", description = "array of spatial unit levels for which the dataset is applicable", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("applicableSpatialUnits")
  public List<@Valid IndicatorSpatialUnitJoinItem> getApplicableSpatialUnits() {
    return applicableSpatialUnits;
  }

  @JsonProperty("applicableSpatialUnits")
  public void setApplicableSpatialUnits(List<@Valid IndicatorSpatialUnitJoinItem> applicableSpatialUnits) {
    this.applicableSpatialUnits = applicableSpatialUnits;
  }

  public IndicatorOverviewType characteristicValue(@Nullable String characteristicValue) {
    this.characteristicValue = characteristicValue;
    return this;
  }

  /**
   * the distuingishing characteristic value of the indicator
   * @return characteristicValue
   */
  
  @Schema(name = "characteristicValue", description = "the distuingishing characteristic value of the indicator", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("characteristicValue")
  public @Nullable String getCharacteristicValue() {
    return characteristicValue;
  }

  @JsonProperty("characteristicValue")
  public void setCharacteristicValue(@Nullable String characteristicValue) {
    this.characteristicValue = characteristicValue;
  }

  public IndicatorOverviewType creationType(CreationTypeEnum creationType) {
    this.creationType = creationType;
    return this;
  }

  /**
   * Get creationType
   * @return creationType
   */
  @NotNull @Valid 
  @Schema(name = "creationType", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("creationType")
  public CreationTypeEnum getCreationType() {
    return creationType;
  }

  @JsonProperty("creationType")
  public void setCreationType(CreationTypeEnum creationType) {
    this.creationType = creationType;
  }

  public IndicatorOverviewType defaultClassificationMapping(@Nullable AbstractClassificationMappingType defaultClassificationMapping) {
    this.defaultClassificationMapping = defaultClassificationMapping;
    return this;
  }

  /**
   * Get defaultClassificationMapping
   * @return defaultClassificationMapping
   */
  @Valid 
  @Schema(name = "defaultClassificationMapping", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("defaultClassificationMapping")
  public @Nullable AbstractClassificationMappingType getDefaultClassificationMapping() {
    return defaultClassificationMapping;
  }

  @JsonProperty("defaultClassificationMapping")
  public void setDefaultClassificationMapping(@Nullable AbstractClassificationMappingType defaultClassificationMapping) {
    this.defaultClassificationMapping = defaultClassificationMapping;
  }

  public IndicatorOverviewType regionalReferenceValues(List<@Valid RegionalReferenceValueType> regionalReferenceValues) {
    this.regionalReferenceValues = regionalReferenceValues;
    return this;
  }

  public IndicatorOverviewType addRegionalReferenceValuesItem(RegionalReferenceValueType regionalReferenceValuesItem) {
    if (this.regionalReferenceValues == null) {
      this.regionalReferenceValues = new ArrayList<>();
    }
    this.regionalReferenceValues.add(regionalReferenceValuesItem);
    return this;
  }

  /**
   * list of optional regional reference values (i.e. regional sum, average, spatiallyUnassignable)
   * @return regionalReferenceValues
   */
  @NotNull 
  @Schema(name = "regionalReferenceValues", description = "list of optional regional reference values (i.e. regional sum, average, spatiallyUnassignable)", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("regionalReferenceValues")
  public List<@Valid RegionalReferenceValueType> getRegionalReferenceValues() {
    return regionalReferenceValues;
  }

  @JsonProperty("regionalReferenceValues")
  public void setRegionalReferenceValues(List<@Valid RegionalReferenceValueType> regionalReferenceValues) {
    this.regionalReferenceValues = regionalReferenceValues;
  }

  public IndicatorOverviewType displayOrder(@Nullable BigDecimal displayOrder) {
    this.displayOrder = displayOrder;
    return this;
  }

  /**
   * an order number to control display order in clients
   * @return displayOrder
   */
  @Valid 
  @Schema(name = "displayOrder", example = "0.0", description = "an order number to control display order in clients", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("displayOrder")
  public @Nullable BigDecimal getDisplayOrder() {
    return displayOrder;
  }

  @JsonProperty("displayOrder")
  public void setDisplayOrder(@Nullable BigDecimal displayOrder) {
    this.displayOrder = displayOrder;
  }

  public IndicatorOverviewType indicatorId(String indicatorId) {
    this.indicatorId = indicatorId;
    return this;
  }

  /**
   * unique identifier of this resource
   * @return indicatorId
   */
  @NotNull 
  @Schema(name = "indicatorId", description = "unique identifier of this resource", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("indicatorId")
  public String getIndicatorId() {
    return indicatorId;
  }

  @JsonProperty("indicatorId")
  public void setIndicatorId(String indicatorId) {
    this.indicatorId = indicatorId;
  }

  public IndicatorOverviewType indicatorName(String indicatorName) {
    this.indicatorName = indicatorName;
    return this;
  }

  /**
   * name of the indicator
   * @return indicatorName
   */
  @NotNull 
  @Schema(name = "indicatorName", description = "name of the indicator", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("indicatorName")
  public String getIndicatorName() {
    return indicatorName;
  }

  @JsonProperty("indicatorName")
  public void setIndicatorName(String indicatorName) {
    this.indicatorName = indicatorName;
  }

  public IndicatorOverviewType indicatorType(@Nullable IndicatorTypeEnum indicatorType) {
    this.indicatorType = indicatorType;
    return this;
  }

  /**
   * Get indicatorType
   * @return indicatorType
   */
  @Valid 
  @Schema(name = "indicatorType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicatorType")
  public @Nullable IndicatorTypeEnum getIndicatorType() {
    return indicatorType;
  }

  @JsonProperty("indicatorType")
  public void setIndicatorType(@Nullable IndicatorTypeEnum indicatorType) {
    this.indicatorType = indicatorType;
  }

  public IndicatorOverviewType interpretation(String interpretation) {
    this.interpretation = interpretation;
    return this;
  }

  /**
   * interpretation of the indicator values
   * @return interpretation
   */
  @NotNull 
  @Schema(name = "interpretation", example = "Higher values indicate a younger population structure.", description = "interpretation of the indicator values", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("interpretation")
  public String getInterpretation() {
    return interpretation;
  }

  @JsonProperty("interpretation")
  public void setInterpretation(String interpretation) {
    this.interpretation = interpretation;
  }

  public IndicatorOverviewType isHeadlineIndicator(Boolean isHeadlineIndicator) {
    this.isHeadlineIndicator = isHeadlineIndicator;
    return this;
  }

  /**
   * boolean value indicating if the indicator is a headline indicator
   * @return isHeadlineIndicator
   */
  @NotNull 
  @Schema(name = "isHeadlineIndicator", example = "true", description = "boolean value indicating if the indicator is a headline indicator", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("isHeadlineIndicator")
  public Boolean getIsHeadlineIndicator() {
    return isHeadlineIndicator;
  }

  @JsonProperty("isHeadlineIndicator")
  public void setIsHeadlineIndicator(Boolean isHeadlineIndicator) {
    this.isHeadlineIndicator = isHeadlineIndicator;
  }

  public IndicatorOverviewType lowestSpatialUnitForComputation(@Nullable String lowestSpatialUnitForComputation) {
    this.lowestSpatialUnitForComputation = lowestSpatialUnitForComputation;
    return this;
  }

  /**
   * identifier/name of the lowest spatial unit for which the indicator can be computed and thus is available (only necessary for computable indicators)
   * @return lowestSpatialUnitForComputation
   */
  
  @Schema(name = "lowestSpatialUnitForComputation", description = "identifier/name of the lowest spatial unit for which the indicator can be computed and thus is available (only necessary for computable indicators)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("lowestSpatialUnitForComputation")
  public @Nullable String getLowestSpatialUnitForComputation() {
    return lowestSpatialUnitForComputation;
  }

  @JsonProperty("lowestSpatialUnitForComputation")
  public void setLowestSpatialUnitForComputation(@Nullable String lowestSpatialUnitForComputation) {
    this.lowestSpatialUnitForComputation = lowestSpatialUnitForComputation;
  }

  public IndicatorOverviewType metadata(CommonMetadataType metadata) {
    this.metadata = metadata;
    return this;
  }

  /**
   * Get metadata
   * @return metadata
   */
  @NotNull @Valid 
  @Schema(name = "metadata", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("metadata")
  public CommonMetadataType getMetadata() {
    return metadata;
  }

  @JsonProperty("metadata")
  public void setMetadata(CommonMetadataType metadata) {
    this.metadata = metadata;
  }

  public IndicatorOverviewType ogcServices(@Nullable List<@Valid OgcServicesType> ogcServices) {
    this.ogcServices = ogcServices;
    return this;
  }

  public IndicatorOverviewType addOgcServicesItem(OgcServicesType ogcServicesItem) {
    if (this.ogcServices == null) {
      this.ogcServices = new ArrayList<>();
    }
    this.ogcServices.add(ogcServicesItem);
    return this;
  }

  /**
   * list of available OGC services for that indicator for different spatial units
   * @return ogcServices
   */
  
  @Schema(name = "ogcServices", description = "list of available OGC services for that indicator for different spatial units", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ogcServices")
  public @Nullable List<@Valid OgcServicesType> getOgcServices() {
    return ogcServices;
  }

  @JsonProperty("ogcServices")
  public void setOgcServices(@Nullable List<@Valid OgcServicesType> ogcServices) {
    this.ogcServices = ogcServices;
  }

  public IndicatorOverviewType ownerId(String ownerId) {
    this.ownerId = ownerId;
    return this;
  }

  /**
   * identifier of the owning group
   * @return ownerId
   */
  @NotNull 
  @Schema(name = "ownerId", description = "identifier of the owning group", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("ownerId")
  public String getOwnerId() {
    return ownerId;
  }

  @JsonProperty("ownerId")
  public void setOwnerId(String ownerId) {
    this.ownerId = ownerId;
  }

  public IndicatorOverviewType processDescription(@Nullable String processDescription) {
    this.processDescription = processDescription;
    return this;
  }

  /**
   * description about how the indicator was computed
   * @return processDescription
   */
  
  @Schema(name = "processDescription", example = "Number of children under 6 divided by total population.", description = "description about how the indicator was computed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("processDescription")
  public @Nullable String getProcessDescription() {
    return processDescription;
  }

  @JsonProperty("processDescription")
  public void setProcessDescription(@Nullable String processDescription) {
    this.processDescription = processDescription;
  }

  public IndicatorOverviewType precision(@Nullable Integer precision) {
    this.precision = precision;
    return this;
  }

  /**
   * Defines the number of decimal places for indicator values. If null, there is no predefined precision for this indicator.
   * @return precision
   */
  
  @Schema(name = "precision", example = "2", description = "Defines the number of decimal places for indicator values. If null, there is no predefined precision for this indicator.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("precision")
  public @Nullable Integer getPrecision() {
    return precision;
  }

  @JsonProperty("precision")
  public void setPrecision(@Nullable Integer precision) {
    this.precision = precision;
  }

  public IndicatorOverviewType referenceDateNote(@Nullable String referenceDateNote) {
    this.referenceDateNote = referenceDateNote;
    return this;
  }

  /**
   * an optional note on the reference date of the indicator
   * @return referenceDateNote
   */
  
  @Schema(name = "referenceDateNote", description = "an optional note on the reference date of the indicator", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("referenceDateNote")
  public @Nullable String getReferenceDateNote() {
    return referenceDateNote;
  }

  @JsonProperty("referenceDateNote")
  public void setReferenceDateNote(@Nullable String referenceDateNote) {
    this.referenceDateNote = referenceDateNote;
  }

  public IndicatorOverviewType referencedGeoresources(@Nullable List<@Valid GeoresourceReferenceType> referencedGeoresources) {
    this.referencedGeoresources = referencedGeoresources;
    return this;
  }

  public IndicatorOverviewType addReferencedGeoresourcesItem(GeoresourceReferenceType referencedGeoresourcesItem) {
    if (this.referencedGeoresources == null) {
      this.referencedGeoresources = new ArrayList<>();
    }
    this.referencedGeoresources.add(referencedGeoresourcesItem);
    return this;
  }

  /**
   * list of references to georesources
   * @return referencedGeoresources
   */
  
  @Schema(name = "referencedGeoresources", description = "list of references to georesources", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("referencedGeoresources")
  public @Nullable List<@Valid GeoresourceReferenceType> getReferencedGeoresources() {
    return referencedGeoresources;
  }

  @JsonProperty("referencedGeoresources")
  public void setReferencedGeoresources(@Nullable List<@Valid GeoresourceReferenceType> referencedGeoresources) {
    this.referencedGeoresources = referencedGeoresources;
  }

  public IndicatorOverviewType referencedIndicators(@Nullable List<@Valid IndicatorReferenceType> referencedIndicators) {
    this.referencedIndicators = referencedIndicators;
    return this;
  }

  public IndicatorOverviewType addReferencedIndicatorsItem(IndicatorReferenceType referencedIndicatorsItem) {
    if (this.referencedIndicators == null) {
      this.referencedIndicators = new ArrayList<>();
    }
    this.referencedIndicators.add(referencedIndicatorsItem);
    return this;
  }

  /**
   * list of references to other indicators
   * @return referencedIndicators
   */
  
  @Schema(name = "referencedIndicators", description = "list of references to other indicators", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("referencedIndicators")
  public @Nullable List<@Valid IndicatorReferenceType> getReferencedIndicators() {
    return referencedIndicators;
  }

  @JsonProperty("referencedIndicators")
  public void setReferencedIndicators(@Nullable List<@Valid IndicatorReferenceType> referencedIndicators) {
    this.referencedIndicators = referencedIndicators;
  }

  public IndicatorOverviewType tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public IndicatorOverviewType addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * list of tag labels for the indicator
   * @return tags
   */
  @NotNull 
  @Schema(name = "tags", example = "[\"demography\",\"children\"]", description = "list of tag labels for the indicator", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("tags")
  public List<String> getTags() {
    return tags;
  }

  @JsonProperty("tags")
  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public IndicatorOverviewType topicReference(String topicReference) {
    this.topicReference = topicReference;
    return this;
  }

  /**
   * id of the last topic hierarchy entity 
   * @return topicReference
   */
  @NotNull 
  @Schema(name = "topicReference", description = "id of the last topic hierarchy entity ", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("topicReference")
  public String getTopicReference() {
    return topicReference;
  }

  @JsonProperty("topicReference")
  public void setTopicReference(String topicReference) {
    this.topicReference = topicReference;
  }

  public IndicatorOverviewType unit(String unit) {
    this.unit = unit;
    return this;
  }

  /**
   * unit of the indicator values
   * @return unit
   */
  @NotNull 
  @Schema(name = "unit", description = "unit of the indicator values", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("unit")
  public String getUnit() {
    return unit;
  }

  @JsonProperty("unit")
  public void setUnit(String unit) {
    this.unit = unit;
  }

  public IndicatorOverviewType userPermissions(@Nullable List<PermissionLevelType> userPermissions) {
    this.userPermissions = userPermissions;
    return this;
  }

  public IndicatorOverviewType addUserPermissionsItem(PermissionLevelType userPermissionsItem) {
    if (this.userPermissions == null) {
      this.userPermissions = new ArrayList<>();
    }
    this.userPermissions.add(userPermissionsItem);
    return this;
  }

  /**
   * list of permissions that are effective on this dataset for the current user
   * @return userPermissions
   */
  
  @Schema(name = "userPermissions", description = "list of permissions that are effective on this dataset for the current user", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userPermissions")
  public @Nullable List<PermissionLevelType> getUserPermissions() {
    return userPermissions;
  }

  @JsonProperty("userPermissions")
  public void setUserPermissions(@Nullable List<PermissionLevelType> userPermissions) {
    this.userPermissions = userPermissions;
  }

  public IndicatorOverviewType isPublic(Boolean isPublic) {
    this.isPublic = isPublic;
    return this;
  }

  /**
   * flag whether the resource is publicly accessible
   * @return isPublic
   */
  @NotNull 
  @Schema(name = "isPublic", description = "flag whether the resource is publicly accessible", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("isPublic")
  public Boolean getIsPublic() {
    return isPublic;
  }

  @JsonProperty("isPublic")
  public void setIsPublic(Boolean isPublic) {
    this.isPublic = isPublic;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IndicatorOverviewType indicatorOverviewType = (IndicatorOverviewType) o;
    return Objects.equals(this.abbreviation, indicatorOverviewType.abbreviation) &&
        Objects.equals(this.permissions, indicatorOverviewType.permissions) &&
        Objects.equals(this.applicableDates, indicatorOverviewType.applicableDates) &&
        Objects.equals(this.applicableSpatialUnits, indicatorOverviewType.applicableSpatialUnits) &&
        Objects.equals(this.characteristicValue, indicatorOverviewType.characteristicValue) &&
        Objects.equals(this.creationType, indicatorOverviewType.creationType) &&
        Objects.equals(this.defaultClassificationMapping, indicatorOverviewType.defaultClassificationMapping) &&
        Objects.equals(this.regionalReferenceValues, indicatorOverviewType.regionalReferenceValues) &&
        Objects.equals(this.displayOrder, indicatorOverviewType.displayOrder) &&
        Objects.equals(this.indicatorId, indicatorOverviewType.indicatorId) &&
        Objects.equals(this.indicatorName, indicatorOverviewType.indicatorName) &&
        Objects.equals(this.indicatorType, indicatorOverviewType.indicatorType) &&
        Objects.equals(this.interpretation, indicatorOverviewType.interpretation) &&
        Objects.equals(this.isHeadlineIndicator, indicatorOverviewType.isHeadlineIndicator) &&
        Objects.equals(this.lowestSpatialUnitForComputation, indicatorOverviewType.lowestSpatialUnitForComputation) &&
        Objects.equals(this.metadata, indicatorOverviewType.metadata) &&
        Objects.equals(this.ogcServices, indicatorOverviewType.ogcServices) &&
        Objects.equals(this.ownerId, indicatorOverviewType.ownerId) &&
        Objects.equals(this.processDescription, indicatorOverviewType.processDescription) &&
        Objects.equals(this.precision, indicatorOverviewType.precision) &&
        Objects.equals(this.referenceDateNote, indicatorOverviewType.referenceDateNote) &&
        Objects.equals(this.referencedGeoresources, indicatorOverviewType.referencedGeoresources) &&
        Objects.equals(this.referencedIndicators, indicatorOverviewType.referencedIndicators) &&
        Objects.equals(this.tags, indicatorOverviewType.tags) &&
        Objects.equals(this.topicReference, indicatorOverviewType.topicReference) &&
        Objects.equals(this.unit, indicatorOverviewType.unit) &&
        Objects.equals(this.userPermissions, indicatorOverviewType.userPermissions) &&
        Objects.equals(this.isPublic, indicatorOverviewType.isPublic);
  }

  @Override
  public int hashCode() {
    return Objects.hash(abbreviation, permissions, applicableDates, applicableSpatialUnits, characteristicValue, creationType, defaultClassificationMapping, regionalReferenceValues, displayOrder, indicatorId, indicatorName, indicatorType, interpretation, isHeadlineIndicator, lowestSpatialUnitForComputation, metadata, ogcServices, ownerId, processDescription, precision, referenceDateNote, referencedGeoresources, referencedIndicators, tags, topicReference, unit, userPermissions, isPublic);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IndicatorOverviewType {\n");
    sb.append("    abbreviation: ").append(toIndentedString(abbreviation)).append("\n");
    sb.append("    permissions: ").append(toIndentedString(permissions)).append("\n");
    sb.append("    applicableDates: ").append(toIndentedString(applicableDates)).append("\n");
    sb.append("    applicableSpatialUnits: ").append(toIndentedString(applicableSpatialUnits)).append("\n");
    sb.append("    characteristicValue: ").append(toIndentedString(characteristicValue)).append("\n");
    sb.append("    creationType: ").append(toIndentedString(creationType)).append("\n");
    sb.append("    defaultClassificationMapping: ").append(toIndentedString(defaultClassificationMapping)).append("\n");
    sb.append("    regionalReferenceValues: ").append(toIndentedString(regionalReferenceValues)).append("\n");
    sb.append("    displayOrder: ").append(toIndentedString(displayOrder)).append("\n");
    sb.append("    indicatorId: ").append(toIndentedString(indicatorId)).append("\n");
    sb.append("    indicatorName: ").append(toIndentedString(indicatorName)).append("\n");
    sb.append("    indicatorType: ").append(toIndentedString(indicatorType)).append("\n");
    sb.append("    interpretation: ").append(toIndentedString(interpretation)).append("\n");
    sb.append("    isHeadlineIndicator: ").append(toIndentedString(isHeadlineIndicator)).append("\n");
    sb.append("    lowestSpatialUnitForComputation: ").append(toIndentedString(lowestSpatialUnitForComputation)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    ogcServices: ").append(toIndentedString(ogcServices)).append("\n");
    sb.append("    ownerId: ").append(toIndentedString(ownerId)).append("\n");
    sb.append("    processDescription: ").append(toIndentedString(processDescription)).append("\n");
    sb.append("    precision: ").append(toIndentedString(precision)).append("\n");
    sb.append("    referenceDateNote: ").append(toIndentedString(referenceDateNote)).append("\n");
    sb.append("    referencedGeoresources: ").append(toIndentedString(referencedGeoresources)).append("\n");
    sb.append("    referencedIndicators: ").append(toIndentedString(referencedIndicators)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    topicReference: ").append(toIndentedString(topicReference)).append("\n");
    sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
    sb.append("    userPermissions: ").append(toIndentedString(userPermissions)).append("\n");
    sb.append("    isPublic: ").append(toIndentedString(isPublic)).append("\n");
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

