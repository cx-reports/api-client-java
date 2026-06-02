package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TemporaryDataCreate {
    private final JsonNode content;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX")
    private final OffsetDateTime expiryDate;

    @JsonCreator
    public TemporaryDataCreate(@JsonProperty("content") JsonNode content,
                               @JsonProperty("expiryDate") OffsetDateTime expiryDate) {
        this.content = content;
        this.expiryDate = expiryDate;
    }

    @JsonProperty("content")
    public JsonNode getContent() {
        return content;
    }

    @JsonProperty("expiryDate")
    public OffsetDateTime getExpiryDate() {
        return expiryDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TemporaryDataCreate that = (TemporaryDataCreate) o;
        return Objects.equals(content, that.content) &&
                Objects.equals(expiryDate, that.expiryDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, expiryDate);
    }

    @Override
    public String toString() {
        return "TemporaryDataCreate{" +
                "content=" + content +
                ", expiryDate=" + expiryDate +
                '}';
    }
}