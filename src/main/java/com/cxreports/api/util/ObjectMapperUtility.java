package com.cxreports.api.util;

import com.cxreports.api.v1.models.ReportQueryParams;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.HashMap;
import java.util.Map;

public class ObjectMapperUtility {
    protected static final PropertyNamingStrategy NAMING_STRATEGY = PropertyNamingStrategies.UPPER_CAMEL_CASE;
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper().setPropertyNamingStrategy(NAMING_STRATEGY).disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS).disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES).registerModule(new JavaTimeModule());
    private static final ObjectMapperUtility instance = new ObjectMapperUtility();

    public static ObjectMapperUtility getInstance() {
        return instance;
    }

    public String serialize(Object obj) throws JsonProcessingException {
        return OBJECT_MAPPER.writeValueAsString(obj);
    }

    public <T> T deserialize(String responseBody, Class<T> classType) throws JsonProcessingException {
        return OBJECT_MAPPER.readValue(responseBody, classType);
    }

    public ObjectNode toObjectNode(Object obj) {
        return OBJECT_MAPPER.valueToTree(obj);
    }

    public Map<String, Object> mapQueryParams(ReportQueryParams query, String defaultTimezone) throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        if (query == null) return null;

        if (query.getParams() != null) map.put("params", serialize(query.getParams()));
        if (query.getData() != null) map.put("data", serialize(query.getData()));
        if (query.getNonce() != null && !query.getNonce().isBlank()) map.put("nonce", query.getNonce());
        if (query.getTimezone() != null && !query.getTimezone().isBlank()) map.put("timezone", query.getTimezone());
        else if (defaultTimezone != null && !defaultTimezone.isBlank()) map.put("timezone", defaultTimezone);
        if (query.getLang() != null && !query.getLang().isBlank()) map.put("lang", query.getLang());
        if (query.getTempDataId() != null) map.put("tempDataId", query.getTempDataId());
        if (query.getFormat() != null) map.put("format", query.getFormat().getValue());
        if (query.getIncludeAttachments() != null) map.put("includeAttachments", query.getIncludeAttachments());
        if (query.getAccessible() != null) map.put("accessible", query.getAccessible());
        if (query.getTheme() != null && !query.getTheme().isBlank()) map.put("theme", query.getTheme());
        if (query.getTemplate() != null && !query.getTemplate().isBlank()) map.put("template", query.getTemplate());
        return map;
    }
}
