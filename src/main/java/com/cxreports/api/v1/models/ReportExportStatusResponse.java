package com.cxreports.api.v1.models;


import com.cxreports.api.util.UtcDateTimeDeserializer;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.time.OffsetDateTime;

/**
 * Represents the status of an exported report.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportExportStatusResponse {

    private int id;
    private String status;
    private boolean isReady;
    private String errorMessage;
    private OffsetDateTime expiryTime;
    private String name;
    private Long contentSize;
    private String contentType;



    @JsonProperty("id")
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @JsonProperty("status")
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @JsonProperty("isReady")
    public boolean isReady() {
        return isReady;
    }

    public void setReady(boolean ready) {
        isReady = ready;
    }

    @JsonProperty("errorMessage")
    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @JsonProperty("expiryTime")
    @JsonDeserialize(using = UtcDateTimeDeserializer.class)
    public OffsetDateTime getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(OffsetDateTime expiryTime) {
        this.expiryTime = expiryTime;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("contentSize")
    public Long getContentSize() {
        return contentSize;
    }

    public void setContentSize(Long contentSize) {
        this.contentSize = contentSize;
    }

    @JsonProperty("contentType")
    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Override
    public String toString() {
        return "ReportExportStatusResponse{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", isReady=" + isReady +
                ", errorMessage='" + errorMessage + '\'' +
                ", expiryTime=" + expiryTime +
                ", name='" + name + '\'' +
                ", contentSize=" + contentSize +
                ", contentType='" + contentType + '\'' +
                '}';
    }
}