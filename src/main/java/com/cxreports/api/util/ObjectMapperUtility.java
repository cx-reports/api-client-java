package com.cxreports.api.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;

public  class ObjectMapperUtility {
    private static final ObjectMapperUtility instance = new ObjectMapperUtility();
    protected static final PropertyNamingStrategy NAMING_STRATEGY = PropertyNamingStrategies.UPPER_CAMEL_CASE;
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
}
