package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import de.hsbo.kommonitor.datamanagement.model.IndicatorPOSTInputTypeValueMapping;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.net.URI;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * IndicatorPOSTInputTypeCategoricalValueMapping
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class IndicatorPOSTInputTypeCategoricalValueMapping extends IndicatorPOSTInputTypeValueMapping implements Serializable {

  private static final long serialVersionUID = 1L;

  private @Nullable String indicatorValue;

  public IndicatorPOSTInputTypeCategoricalValueMapping() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public IndicatorPOSTInputTypeCategoricalValueMapping(LocalDate timestamp) {
    super(timestamp);
  }

  public IndicatorPOSTInputTypeCategoricalValueMapping indicatorValue(@Nullable String indicatorValue) {
    this.indicatorValue = indicatorValue;
    return this;
  }

  /**
   * the text-based categorical value of the indicator for the timestamp
   * @return indicatorValue
   */
  
  @Schema(name = "indicatorValue", example = "high", description = "the text-based categorical value of the indicator for the timestamp", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicatorValue")
  public @Nullable String getIndicatorValue() {
    return indicatorValue;
  }

  @JsonProperty("indicatorValue")
  public void setIndicatorValue(@Nullable String indicatorValue) {
    this.indicatorValue = indicatorValue;
  }


  public IndicatorPOSTInputTypeCategoricalValueMapping timestamp(LocalDate timestamp) {
    super.timestamp(timestamp);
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
    IndicatorPOSTInputTypeCategoricalValueMapping indicatorPOSTInputTypeCategoricalValueMapping = (IndicatorPOSTInputTypeCategoricalValueMapping) o;
    return Objects.equals(this.indicatorValue, indicatorPOSTInputTypeCategoricalValueMapping.indicatorValue) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(indicatorValue, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IndicatorPOSTInputTypeCategoricalValueMapping {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    indicatorValue: ").append(toIndentedString(indicatorValue)).append("\n");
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

