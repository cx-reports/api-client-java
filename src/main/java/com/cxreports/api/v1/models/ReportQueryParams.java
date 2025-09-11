package com.cxreports.api.v1.models;

import com.cxreports.api.v1.services.util.ExportFormat;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportQueryParams {
    private JsonNode params;
    private JsonNode data;
    private Integer tempDataId;
    private String nonce;
    private String timezone;
    private ExportFormat format;

    private ReportQueryParams(Builder builder) {
        this.params = builder.params;
        this.data = builder.data;
        this.tempDataId = builder.tempDataId;
        this.nonce = builder.nonce;
        this.timezone = builder.timezone;
        this.format = builder.format;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce, @JsonProperty("params") JsonNode params, @JsonProperty("data") JsonNode data, @JsonProperty("tempDataId") Integer tempDataId, @JsonProperty("timezone") String timezone) {
        this.params = params;
        this.data = data;
        this.tempDataId = tempDataId;
        this.nonce = nonce;
        this.timezone = timezone;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce) {
        this.params = null;
        this.data = null;
        this.tempDataId = null;
        this.nonce = nonce;
        this.timezone = null;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("params") JsonNode params) {
        this.params = params;
        this.data = null;
        this.tempDataId = null;
        this.nonce = null;
        this.timezone = null;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("params") JsonNode params, @JsonProperty("data") JsonNode data) {
        this.params = params;
        this.data = data;
        this.tempDataId = null;
        this.nonce = null;
        this.timezone = null;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("nonce") String nonce, @JsonProperty("params") JsonNode params, @JsonProperty("tempDataId") Integer tempDataId) {
        this.params = params;
        this.data = null;
        this.tempDataId = tempDataId;
        this.nonce = nonce;
        this.timezone = null;
    }

    @JsonCreator
    public ReportQueryParams(@JsonProperty("params") JsonNode params, @JsonProperty("tempDataId") Integer tempDataId) {
        this.params = params;
        this.data = null;
        this.tempDataId = tempDataId;
        this.timezone = null;
        this.nonce = null;
    }

    @JsonProperty("params")
    public JsonNode getParams() {
        return params;
    }

    public void setParams(JsonNode params) {
        this.params = params;
    }

    @JsonProperty("data")
    public JsonNode getData() {
        return data;
    }

    public void setData(JsonNode data) {
        this.data = data;
    }

    @JsonProperty("tempDataId")
    public Integer getTempDataId() {
        return tempDataId;
    }

    public void setTempDataId(Integer tempDataId) {
        this.tempDataId = tempDataId;
    }

    @JsonProperty("nonce")
    public String getNonce() {
        return nonce;
    }

    public void setNonce(String nonce) {
        this.nonce = nonce;
    }

    @JsonProperty("timezone")
    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    @JsonProperty("format")
    public ExportFormat getFormat() {
        return format;
    }

    public void setFormat(ExportFormat format) {
        this.format = format;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportQueryParams that = (ReportQueryParams) o;
        return Objects.equals(params, that.params) && Objects.equals(data, that.data) && Objects.equals(tempDataId, that.tempDataId) && Objects.equals(nonce, that.nonce) && Objects.equals(timezone, that.timezone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(params, data, tempDataId, nonce, timezone);
    }

    @Override
    public String toString() {
        return "ReportQueryParams{" + "params=" + params + ", data=" + data + ", tempDataId=" + tempDataId + ", nonce='" + nonce + '\'' + ", timezone='" + timezone + '\'' + '}';
    }

    public static class Builder {
        private JsonNode params;
        private JsonNode data;
        private Integer tempDataId;
        private String nonce;
        private String timezone;
        private ExportFormat format;


        public Builder params(JsonNode params) {
            this.params = params;
            return this;
        }

        public Builder data(JsonNode data) {
            this.data = data;
            return this;
        }

        public Builder tempDataId(Integer tempDataId) {
            this.tempDataId = tempDataId;
            return this;
        }

        public Builder nonce(String nonce) {
            this.nonce = nonce;
            return this;
        }

        public Builder timezone(String timezone) {
            this.timezone = timezone;
            return this;
        }

        public Builder format(ExportFormat format) {
            this.format = format;
            return this;
        }

        public ReportQueryParams build() {
            return new ReportQueryParams(this);
        }
    }

}
