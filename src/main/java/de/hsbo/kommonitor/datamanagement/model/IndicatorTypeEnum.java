package de.hsbo.kommonitor.datamanagement.model;

import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * indicates whether the indicator is a status indicator (values represent the extent of the watched phenomenon for a certain point in time) or a dynamic indicator (values represent the change of extent of the watched phenomenon within a certain period of time)
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public enum IndicatorTypeEnum implements Serializable {
  
  STATUS_ABSOLUTE("STATUS_ABSOLUTE"),
  
  DYNAMIC_ABSOLUTE("DYNAMIC_ABSOLUTE"),
  
  STATUS_RELATIVE("STATUS_RELATIVE"),
  
  DYNAMIC_RELATIVE("DYNAMIC_RELATIVE"),
  
  STATUS_STANDARDIZED("STATUS_STANDARDIZED"),
  
  DYNAMIC_STANDARDIZED("DYNAMIC_STANDARDIZED");

  private final String value;

  IndicatorTypeEnum(String value) {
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
  public static IndicatorTypeEnum fromValue(String value) {
    for (IndicatorTypeEnum b : IndicatorTypeEnum.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

