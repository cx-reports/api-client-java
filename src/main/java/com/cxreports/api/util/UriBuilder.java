package com.cxreports.api.util;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UriBuilder {
    public static URI getUri(
            String baseUrl,
            String apiPath,
            String endpointPath,
            Map<String, Object> queryParams) throws URISyntaxException {

        URI baseUri = new URI(baseUrl);
        String path = removeTrailingSlash(baseUri.getPath()) + removeTrailingSlash(apiPath) + "/" + removeLeadingSlash(endpointPath);
        // Build the scheme/authority/path portion, letting URI escape the path component.
        URI withPath = new URI(baseUri.getScheme(), baseUri.getAuthority(), path, null, null);

        if (queryParams == null || queryParams.isEmpty()) {
            return withPath;
        }

        String queryString = queryParams.entrySet().stream()
                .filter(e -> e.getValue() != null)
                .flatMap(e -> (e.getValue() instanceof Collection ? ((Collection<?>) e.getValue()).stream() : Stream.of(e.getValue()))
                        .map(value -> encode(e.getKey()) + "=" + encode(String.valueOf(value))))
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
