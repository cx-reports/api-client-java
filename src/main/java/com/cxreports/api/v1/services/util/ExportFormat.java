package com.cxreports.api.v1.services.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ExportFormat {

    PDF("pdf"),
    DOCX("docx"),
    XLSX("xlsx"),
    PPTX("pptx"),
    HTML("html");

    private final String value;

    ExportFormat(String value) {
        this.value = value;
    }

    /**
     * Parses a string value into an {@link ExportFormat} enum.
     *
     * @param value the string representation of the format
     * @return the matching {@link ExportFormat}
     * @throws IllegalArgumentException if the value doesn't match any format
     */
    @JsonCreator
    public static ExportFormat fromString(String value) {
        for (ExportFormat format : ExportFormat.values()) {
            if (format.value.equalsIgnoreCase(value)) {
                return format;
            }
        }
        throw new IllegalArgumentException("Unsupported export format: " + value);
    }

    /**
     * Gets the string representation of the export format.
     *
     * @return the format as a lowercase string (e.g., "pdf", "docx")
     */
    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}