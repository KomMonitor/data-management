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
 * Defines assignable colors for different feature styles, such as POI, LOI and AOI colors.
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public enum ColorType implements Serializable {
  
  WHITE("white"),
  
  RED("red"),
  
  ORANGE("orange"),
  
  BEIGE("beige"),
  
  GREEN("green"),
  
  BLUE("blue"),
  
  PURPLE("purple"),
  
  PINK("pink"),
  
  GRAY("gray"),
  
  BLACK("black");

  private final String value;

  ColorType(String value) {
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
  public static ColorType fromValue(String value) {
    for (ColorType b : ColorType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

