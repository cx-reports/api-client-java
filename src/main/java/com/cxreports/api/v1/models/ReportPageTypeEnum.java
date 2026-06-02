package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ReportPageTypeEnum {

    PAGE("page"),
    SUBREPORT("subreport"),
    DOCUMENT_MERGE("document-merge");

    private final String value;

    ReportPageTypeEnum(String value) {
        this.value = value;
    }

    /**
     * Parses a string value into a {@link ReportPageTypeEnum}.
     *
     * @param value the string representation of the page type
     * @return the matching {@link ReportPageTypeEnum}
     * @throws IllegalArgumentException if the value doesn't match any page type
     */
    @JsonCreator
    public static ReportPageTypeEnum fromString(String value) {
        for (ReportPageTypeEnum type : ReportPageTypeEnum.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unsupported report page type: " + value);
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
