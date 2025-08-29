package com.cxreports.api.util;

import com.cxreports.api.v1.models.CxReportsClientConfig;
import com.cxreports.api.v1.models.ReportQueryParams;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;

import java.util.HashMap;
import java.util.Map;

public class ObjectMapperUtility {
    protected static final PropertyNamingStrategy NAMING_STRATEGY = PropertyNamingStrategies.UPPER_CAMEL_CASE;
    private static final ObjectMapperUtility instance = new ObjectMapperUtility();
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper().setPropertyNamingStrategy(NAMING_STRATEGY);

    public static ObjectMapperUtility getInstance() {
        return instance;
    }

    public String serialize(Object obj) throws JsonProcessingException {
        return OBJECT_MAPPER.writeValueAsString(obj);
    }

    public <T> T deserialize(String responseBody, Class<T> classType) throws JsonProcessingException {
        return OBJECT_MAPPER.readValue(responseBody, classType);
    }

    public Map<String, Object> encodeQueryParams(ReportQueryParams query, CxReportsClientConfig config) throws JsonProcessingException {
        Map<String, Object> map = new HashMap<>();
        if (query == null) return null;

        if (!query.getParams().isNull()) map.put("params", serialize(query.getParams()));
        if (!query.getData().isNull()) map.put("data", query.getData());
        if (!query.getNonce().isBlank()) map.put("nonce", query.getNonce());
        if (!query.getTimezone().isBlank()) map.put("timezone", query.getTimezone());
        else if (!config.getDefaultTimezone().isBlank()) map.put("timezone", config.getDefaultTimezone());
        if (query.getTempDataId() != null) map.put("tempDataId", query.getTempDataId());

        return map;
    }
}
