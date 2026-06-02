package com.cxreports.api.util;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UriBuilderTest {

    @Test
    void getUri_ShouldBuildPath_WithoutQuery() throws Exception {
        URI uri = UriBuilder.getUri("https://api.test", "/api/v1/", "ws/1/reports", null);
        assertEquals("https://api.test/api/v1/ws/1/reports", uri.toString());
    }

    @Test
    void getUri_ShouldNormalizeSlashes() throws Exception {
        URI uri = UriBuilder.getUri("https://api.test", "/api/v1/", "/ws/1/reports", null);
        assertEquals("https://api.test/api/v1/ws/1/reports", uri.toString());
    }

    @Test
    void getUri_ShouldSkipNullQueryValues() throws Exception {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("type", "invoice");
        query.put("missing", null);

        URI uri = UriBuilder.getUri("https://api.test", "/api/v1/", "ws/1/reports", query);

        assertEquals("https://api.test/api/v1/ws/1/reports?type=invoice", uri.toString());
        assertFalse(uri.toString().contains("missing"));
    }

    @Test
    void getUri_ShouldUrlEncodeQueryValues() throws Exception {
        Map<String, Object> query = new LinkedHashMap<>();
        // A serialized JSON params value contains reserved characters that must be escaped.
        query.put("params", "{\"a\":\"b c\",\"x\":\"1&2=3\"}");

        URI uri = UriBuilder.getUri("https://api.test", "/api/v1/", "ws/1/reports/5/pdf", query);

        String rawQuery = uri.getRawQuery();
        // Braces, quotes, ampersand and equals inside the value must be percent/plus-encoded,
        // so they cannot be mistaken for query delimiters.
        assertFalse(rawQuery.contains("{"));
        assertFalse(rawQuery.contains("\""));
        // The encoded value's '&'/'=' must not appear raw: a single key, one delimiter.
        assertEquals("params", rawQuery.substring(0, rawQuery.indexOf('=')));
        assertFalse(rawQuery.contains("&"));
        // Round-trips back to the original value once decoded.
        assertEquals("{\"a\":\"b c\",\"x\":\"1&2=3\"}", uri.getQuery().substring(uri.getQuery().indexOf('=') + 1));
    }
}
