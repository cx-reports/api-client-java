package com.cxreports.api.util;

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

        URI baseUri = new URI(baseUrl);
        // Build the scheme/authority/path portion, letting URI escape the path component.
        URI withPath = new URI(baseUri.getScheme(), baseUri.getAuthority(), path, null, null);

        if (queryParams == null || queryParams.isEmpty()) {
            return withPath;
        }

        String queryString = queryParams.entrySet().stream()
                .filter(e -> e.getValue() != null)
                .map(e -> encode(e.getKey()) + "=" + encode(String.valueOf(e.getValue())))
                .collect(Collectors.joining("&"));

        if (queryString.isEmpty()) {
            return withPath;
        }

        // The query is already percent-encoded, so build the final URI from the raw string
        // to avoid the multi-argument constructor re-encoding the separators.
        return new URI(withPath.toASCIIString() + "?" + queryString);
    }

    private static String removeTrailingSlash(String s) {
        return (s != null && s.endsWith("/")) ? s.replaceAll("/+$", "") : s;
    }

    private static String removeLeadingSlash(String s) {
        return (s != null && s.startsWith("/")) ? s.replaceAll("^/+", "") : s;
    }

    private static String encode(String s) {
        // URLEncoder applies application/x-www-form-urlencoded rules, which encode a space as
        // '+'. Generic URI query parsing does not turn '+' back into a space, so emit %20 to keep
        // the value unambiguous when round-tripped.
        return URLEncoder.encode(s, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
