package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonValue;
import de.hsbo.kommonitor.datamanagement.model.AbstractClassificationMappingType;
import de.hsbo.kommonitor.datamanagement.model.ClassificationTypeEnum;
import de.hsbo.kommonitor.datamanagement.model.DefaultClassificationMappingItemType;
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
 * DefaultClassificationMappingType
 */


@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class DefaultClassificationMappingType extends AbstractClassificationMappingType implements Serializable {

  private static final long serialVersionUID = 1L;

  /**
   * the classification method as enumeration
   */
  public enum ClassificationMethodEnum implements Serializable {
    REGIONAL_DEFAULT("REGIONAL_DEFAULT"),
    
    JENKS("JENKS"),
    
    EQUAL_INTERVAL("EQUAL_INTERVAL"),
    
    QUANTILE("QUANTILE");

    private final String value;

    ClassificationMethodEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ClassificationMethodEnum fromValue(String value) {
      for (ClassificationMethodEnum b : ClassificationMethodEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private ClassificationMethodEnum classificationMethod;

  private @Nullable List<String> individualColors = new ArrayList<>();

  private @Nullable List<String> labels = new ArrayList<>();

  private List<@Valid DefaultClassificationMappingItemType> items = new ArrayList<>();

  public DefaultClassificationMappingType() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public DefaultClassificationMappingType(ClassificationMethodEnum classificationMethod, List<@Valid DefaultClassificationMappingItemType> items, String colorBrewerSchemeName, BigDecimal numClasses) {
    super(colorBrewerSchemeName, numClasses);
    this.classificationMethod = classificationMethod;
    this.items = items;
  }

  public DefaultClassificationMappingType classificationMethod(ClassificationMethodEnum classificationMethod) {
    this.classificationMethod = classificationMethod;
    return this;
  }

  /**
   * the classification method as enumeration
   * @return classificationMethod
   */
  @NotNull 
  @Schema(name = "classificationMethod", description = "the classification method as enumeration", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("classificationMethod")
  public ClassificationMethodEnum getClassificationMethod() {
    return classificationMethod;
  }

  @JsonProperty("classificationMethod")
  public void setClassificationMethod(ClassificationMethodEnum classificationMethod) {
    this.classificationMethod = classificationMethod;
  }

  public DefaultClassificationMappingType individualColors(@Nullable List<String> individualColors) {
    this.individualColors = individualColors;
    return this;
  }

  public DefaultClassificationMappingType addIndividualColorsItem(String individualColorsItem) {
    if (this.individualColors == null) {
      this.individualColors = new ArrayList<>();
    }
    this.individualColors.add(individualColorsItem);
    return this;
  }

  /**
   * array of individual colors used for classification as hex color code
   * @return individualColors
   */
  
  @Schema(name = "individualColors", description = "array of individual colors used for classification as hex color code", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("individualColors")
  public @Nullable List<String> getIndividualColors() {
    return individualColors;
  }

  @JsonProperty("individualColors")
  public void setIndividualColors(@Nullable List<String> individualColors) {
    this.individualColors = individualColors;
  }

  public DefaultClassificationMappingType labels(@Nullable List<String> labels) {
    this.labels = labels;
    return this;
  }

  public DefaultClassificationMappingType addLabelsItem(String labelsItem) {
    if (this.labels == null) {
      this.labels = new ArrayList<>();
    }
    this.labels.add(labelsItem);
    return this;
  }

  /**
   * array of labels for each class
   * @return labels
   */
  
  @Schema(name = "labels", description = "array of labels for each class", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("labels")
  public @Nullable List<String> getLabels() {
    return labels;
  }

  @JsonProperty("labels")
  public void setLabels(@Nullable List<String> labels) {
    this.labels = labels;
  }

  public DefaultClassificationMappingType items(List<@Valid DefaultClassificationMappingItemType> items) {
    this.items = items;
    return this;
  }

  public DefaultClassificationMappingType addItemsItem(DefaultClassificationMappingItemType itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

  /**
   * array of classification mapping items. each item holds the break values for a certain spatial unit. not all spatial units of a certain indicator must be set.
   * @return items
   */
  @NotNull 
  @Schema(name = "items", description = "array of classification mapping items. each item holds the break values for a certain spatial unit. not all spatial units of a certain indicator must be set.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("items")
  public List<@Valid DefaultClassificationMappingItemType> getItems() {
    return items;
  }

  @JsonProperty("items")
  public void setItems(List<@Valid DefaultClassificationMappingItemType> items) {
    this.items = items;
  }


  public DefaultClassificationMappingType classificationType(ClassificationTypeEnum classificationType) {
    super.classificationType(classificationType);
    return this;
  }

  public DefaultClassificationMappingType colorBrewerSchemeName(String colorBrewerSchemeName) {
    super.colorBrewerSchemeName(colorBrewerSchemeName);
    return this;
  }

  public DefaultClassificationMappingType numClasses(BigDecimal numClasses) {
    super.numClasses(numClasses);
    return this;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DefaultClassificationMappingType defaultClassificationMappingType = (DefaultClassificationMappingType) o;
    return Objects.equals(this.classificationMethod, defaultClassificationMappingType.classificationMethod) &&
        Objects.equals(this.individualColors, defaultClassificationMappingType.individualColors) &&
        Objects.equals(this.labels, defaultClassificationMappingType.labels) &&
        Objects.equals(this.items, defaultClassificationMappingType.items) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(classificationMethod, individualColors, labels, items, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DefaultClassificationMappingType {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    classificationMethod: ").append(toIndentedString(classificationMethod)).append("\n");
    sb.append("    individualColors: ").append(toIndentedString(individualColors)).append("\n");
    sb.append("    labels: ").append(toIndentedString(labels)).append("\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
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

