package com.cxreports.api.v1.models;

import com.cxreports.api.v1.services.util.ExportFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Request body for rendering and downloading a report with a POST request.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportExportRequest {
    private final JsonNode params;
    private final JsonNode data;
    private final String lang;
    private final String timezone;
    private final ExportFormat format;
    private final Boolean includeAttachments;
    private final String template;
    private final String theme;
    private final String password;
    private final Boolean allowPrinting;
    private final Boolean allowCopying;
    private final Boolean accessible;

    private ReportExportRequest(Builder builder) {
        this.params = builder.params;
        this.data = builder.data;
        this.lang = builder.lang;
        this.timezone = builder.timezone;
        this.format = builder.format;
        this.includeAttachments = builder.includeAttachments;
        this.template = builder.template;
        this.theme = builder.theme;
        this.password = builder.password;
        this.allowPrinting = builder.allowPrinting;
        this.allowCopying = builder.allowCopying;
        this.accessible = builder.accessible;
    }

    @JsonProperty("params")
    public JsonNode getParams() {
        return params;
    }

    @JsonProperty("data")
    public JsonNode getData() {
        return data;
    }

    @JsonProperty("lang")
    public String getLang() {
        return lang;
    }

    @JsonProperty("timezone")
    public String getTimezone() {
        return timezone;
    }

    @JsonProperty("format")
    public ExportFormat getFormat() {
        return format;
    }

    @JsonProperty("includeAttachments")
    public Boolean getIncludeAttachments() {
        return includeAttachments;
    }

    @JsonProperty("template")
    public String getTemplate() {
        return template;
    }

    @JsonProperty("theme")
    public String getTheme() {
        return theme;
    }

    @JsonProperty("password")
    public String getPassword() {
        return password;
    }

    @JsonProperty("allowPrinting")
    public Boolean getAllowPrinting() {
        return allowPrinting;
    }

    @JsonProperty("allowCopying")
    public Boolean getAllowCopying() {
        return allowCopying;
    }

    @JsonProperty("accessible")
    public Boolean getAccessible() {
        return accessible;
    }

    /** Leaves the password out, so that it doesn't end up in logs. */
    @Override
    public String toString() {
        return "ReportExportRequest{" +
                "params=" + params +
                ", data=" + data +
                ", lang='" + lang + '\'' +
                ", timezone='" + timezone + '\'' +
                ", format=" + format +
                ", includeAttachments=" + includeAttachments +
                ", template='" + template + '\'' +
                ", theme='" + theme + '\'' +
                ", allowPrinting=" + allowPrinting +
                ", allowCopying=" + allowCopying +
                ", accessible=" + accessible +
                '}';
    }

    public static class Builder {
        private JsonNode params;
        private JsonNode data;
        private String lang;
        private String timezone;
        private ExportFormat format;
        private Boolean includeAttachments;
        private String template;
        private String theme;
        private String password;
        private Boolean allowPrinting;
        private Boolean allowCopying;
        private Boolean accessible;

        public Builder params(JsonNode params) {
            this.params = params;
            return this;
        }

        public Builder data(JsonNode data) {
            this.data = data;
            return this;
        }

        /** Preferred language of the report (e.g. "en", "de"). */
        public Builder lang(String lang) {
            this.lang = lang;
            return this;
        }

        /** Timezone of the report. When not set, the default timezone of the client is used. */
        public Builder timezone(String timezone) {
            this.timezone = timezone;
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

        /** Report template code or id. */
        public Builder template(String template) {
            this.template = template;
            return this;
        }

        /** Theme code or id. */
        public Builder theme(String theme) {
            this.theme = theme;
            return this;
        }

        /**
         * Password needed to open the document. Requires CxReports 1.26.1 or newer for PDF, and 1.29.0 for DOCX,
         * XLSX and PPTX. Versions before 1.26.1 ignore it and return an unprotected document.
         */
        public Builder password(String password) {
            this.password = password;
            return this;
        }

        /** Whether the PDF may be printed. */
        public Builder allowPrinting(Boolean allowPrinting) {
            this.allowPrinting = allowPrinting;
            return this;
        }

        /** Whether content may be copied from the PDF. */
        public Builder allowCopying(Boolean allowCopying) {
            this.allowCopying = allowCopying;
            return this;
        }

        /** When true, the PDF is generated as an accessible document (PDF/UA-1). */
        public Builder accessible(Boolean accessible) {
            this.accessible = accessible;
            return this;
        }

        public ReportExportRequest build() {
            return new ReportExportRequest(this);
        }
    }
}
