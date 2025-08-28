package com.cxreports.api.v1.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CxReportsClientConfig {

    private final String baseUrl;
    private final String authToken;
    private final Integer defaultWorkspaceId;
    private final String defaultWorkspaceCode;
    private final String defaultTimezone;

    @JsonCreator
    public CxReportsClientConfig(
            @JsonProperty("baseUrl") String baseUrl,
            @JsonProperty("authToken") String authToken,
            @JsonProperty("defaultWorkspaceId") Integer defaultWorkspaceId,
            @JsonProperty("defaultWorkspaceCode") String defaultWorkspaceCode,
            @JsonProperty("defaultTimezone") String defaultTimezone) {

        this.baseUrl = baseUrl;
        this.authToken = authToken;
        this.defaultWorkspaceId = defaultWorkspaceId;
        this.defaultWorkspaceCode = defaultWorkspaceCode;
        this.defaultTimezone = defaultTimezone;
    }

    @JsonProperty("baseUrl")
    public String getBaseUrl() {
        return baseUrl;
    }

    @JsonProperty("authToken")
    public String getAuthToken() {
        return authToken;
    }

    @JsonProperty("defaultWorkspaceId")
    public Integer getDefaultWorkspaceId() {
        return defaultWorkspaceId;
    }

    @JsonProperty("defaultWorkspaceCode")
    public String getDefaultWorkspaceCode() {
        return defaultWorkspaceCode;
    }

    @JsonProperty("defaultTimezone")
    public String getDefaultTimezone() {
        return defaultTimezone;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CxReportsClientConfig that = (CxReportsClientConfig) o;
        return baseUrl.equals(that.baseUrl) &&
                authToken.equals(that.authToken) &&
                Objects.equals(defaultWorkspaceId, that.defaultWorkspaceId) &&
                Objects.equals(defaultWorkspaceCode, that.defaultWorkspaceCode) &&
                Objects.equals(defaultTimezone, that.defaultTimezone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseUrl, authToken, defaultWorkspaceId, defaultWorkspaceCode, defaultTimezone);
    }

    @Override
    public String toString() {
        return "CxReportsClientConfig{" +
                "baseUrl='" + baseUrl + '\'' +
                ", authToken='" + authToken + '\'' +
                ", defaultWorkspaceId=" + defaultWorkspaceId +
                ", defaultWorkspaceCode='" + defaultWorkspaceCode + '\'' +
                ", defaultTimezone='" + defaultTimezone + '\'' +
                '}';
    }
}