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
    private String lang;
    private ExportFormat format;
    private Boolean includeAttachments;
    private String theme;
    private String template;
    private Boolean accessible;

    private ReportQueryParams(Builder builder) {
        this.params = builder.params;
        this.data = builder.data;
        this.tempDataId = builder.tempDataId;
        this.nonce = builder.nonce;
        this.timezone = builder.timezone;
        this.lang = builder.lang;
        this.format = builder.format;
        this.includeAttachments = builder.includeAttachments;
        this.theme = builder.theme;
        this.template = builder.template;
        this.accessible = builder.accessible;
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

    /** Optional preferred language of the report (e.g. "en", "de"). */
    @JsonProperty("lang")
    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    @JsonProperty("format")
    public ExportFormat getFormat() {
        return format;
    }

    public void setFormat(ExportFormat format) {
        this.format = format;
    }

    /** When true, the report and its data attachments are zipped together. */
    @JsonProperty("includeAttachments")
    public Boolean getIncludeAttachments() {
        return includeAttachments;
    }

    public void setIncludeAttachments(Boolean includeAttachments) {
        this.includeAttachments = includeAttachments;
    }

    /**
     * Optional theme code or identifier for PDF/report export styling.
     * When present, included in the request body or query .
     */
    @JsonProperty("theme")
    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    /**
     * Optional report template code or identifier for PDF/report export.
     * When present, included in the request body or query.
     */
    @JsonProperty("template")
    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    /** When true, the PDF is generated as an accessible document (PDF/UA-1). */
    @JsonProperty("accessible")
    public Boolean getAccessible() {
        return accessible;
    }

    public void setAccessible(Boolean accessible) {
        this.accessible = accessible;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReportQueryParams that = (ReportQueryParams) o;
        return Objects.equals(params, that.params) && Objects.equals(data, that.data) && Objects.equals(tempDataId, that.tempDataId) && Objects.equals(nonce, that.nonce) && Objects.equals(timezone, that.timezone) && Objects.equals(lang, that.lang) && format == that.format && Objects.equals(includeAttachments, that.includeAttachments) && Objects.equals(theme, that.theme) && Objects.equals(template, that.template) && Objects.equals(accessible, that.accessible);
    }

    @Override
    public int hashCode() {
        return Objects.hash(params, data, tempDataId, nonce, timezone, lang, format, includeAttachments, theme, template, accessible);
    }

    @Override
    public String toString() {
        return "ReportQueryParams{" + "params=" + params + ", data=" + data + ", tempDataId=" + tempDataId + ", nonce='" + nonce + '\'' + ", timezone='" + timezone + '\'' + ", lang='" + lang + '\'' + ", format=" + format + ", includeAttachments=" + includeAttachments + ", theme='" + theme + '\'' + ", template='" + template + '\'' + ", accessible=" + accessible + '}';
    }

    public static class Builder {
        private JsonNode params;
        private JsonNode data;
        private Integer tempDataId;
        private String nonce;
        private String timezone;
        private String lang;
        private ExportFormat format;
        private Boolean includeAttachments;
        private String theme;
        private String template;
        private Boolean accessible;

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

        /** Optional preferred language of the report (e.g. "en", "de"). */
        public Builder lang(String lang) {
            this.lang = lang;
            return this;
        }

        public Builder format(ExportFormat format) {
            this.format = format;
            return this;
        }

        /** When true, the report and its data attachments are zipped together. */
        public Builder includeAttachments(Boolean includeAttachments) {
            this.includeAttachments = includeAttachments;
            return this;
        }

        /** Optional theme code for PDF/report export. */
        public Builder theme(String theme) {
            this.theme = theme;
            return this;
        }

        /** Optional report template code for PDF/report export. */
        public Builder template(String template) {
            this.template = template;
            return this;
        }

        /** When true, the PDF is generated as an accessible document (PDF/UA-1). */
        public Builder accessible(Boolean accessible) {
            this.accessible = accessible;
            return this;
        }

        public ReportQueryParams build() {
            return new ReportQueryParams(this);
        }
    }

}
