package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TemporaryDataResponse {
    private final int tempDataId;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX")
    private final OffsetDateTime expiryDate;

    @JsonCreator
    public TemporaryDataResponse(@JsonProperty("tempDataId") int tempDataId,
                                 @JsonProperty("expiryDate") OffsetDateTime expiryDate) {
        this.tempDataId = tempDataId;
        this.expiryDate = Objects.requireNonNull(expiryDate, "Expiry Date cannot be null");
    }

    @JsonProperty("tempDataId")
    public int getTempDataId() {
        return tempDataId;
    }

    @JsonProperty("expiryDate")
    public OffsetDateTime getExpiryDate() {
        return expiryDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TemporaryDataResponse that = (TemporaryDataResponse) o;
        return tempDataId == that.tempDataId &&
                Objects.equals(expiryDate, that.expiryDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tempDataId, expiryDate);
    }

    @Override
    public String toString() {
        return "TemporaryData{" +
                "tempDataId=" + tempDataId +
                ", expiryDate=" + expiryDate +
                '}';
    }
}
