package com.cxreports.api.client;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.stream.Collectors;

public class UriBuilder {
    public static URI getUri(
            String baseUrl,
            String apiPath,
            String endpointPath,
            Map<String, Object> queryParams) throws URISyntaxException {

        String path = removeTrailingSlash(apiPath) + "/" + removeLeadingSlash(endpointPath);
        String queryString = "";
        if (queryParams != null && !queryParams.isEmpty()) {
            queryString = queryParams.entrySet().stream()
                    .filter(e -> e.getValue() != null)
                    .map(e -> encode(e.getKey()) + "=" + encode(e.getValue().toString()))
                    .collect(Collectors.joining("&"));
        }

        URI baseUri = new URI(baseUrl);
        return new URI(
                baseUri.getScheme(),
                baseUri.getAuthority(),
                path,
                queryString.isEmpty() ? null : queryString,
                null
        );

    }

    private static String removeTrailingSlash(String s) {
        return (s != null && s.endsWith("/")) ? s.replaceAll("/+$", "") : s;
    }

    private static String removeLeadingSlash(String s) {
        return (s != null && s.startsWith("/")) ? s.replaceAll("^/+", "") : s;
    }

    private static String encode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }
}
