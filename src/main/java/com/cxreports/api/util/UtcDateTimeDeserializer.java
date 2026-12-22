package com.cxreports.api.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;

/**
 * Reads a date and time that the server may send without an offset. Such a value is in UTC.
 */
public class UtcDateTimeDeserializer extends JsonDeserializer<OffsetDateTime> {
    @Override
    public OffsetDateTime deserialize(JsonParser parser, DeserializationContext context) throws IOException {
        TemporalAccessor value = DateTimeFormatter.ISO_DATE_TIME.parseBest(parser.getText(), OffsetDateTime::from, LocalDateTime::from);
        return value instanceof OffsetDateTime
                ? ((OffsetDateTime) value).withOffsetSameInstant(ZoneOffset.UTC)
                : ((LocalDateTime) value).atOffset(ZoneOffset.UTC);
    }
}
