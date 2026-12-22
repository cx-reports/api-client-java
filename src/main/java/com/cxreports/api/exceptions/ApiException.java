package com.cxreports.api.exceptions;

/**
 * Thrown to indicate an error occurred while interacting with the CxReports API.
 * <p>
 * This exception can take multiple message fragments, which will be concatenated
 * with spaces to form a single message.
 */
public class ApiException extends RuntimeException {

    private final Integer statusCode;

    public ApiException(String... messages) {
        super(concatStrings(messages));
        this.statusCode = null;
    }

    public ApiException(int statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    /**
     * @return the HTTP status of the error response, or null when the error did not come from one
     */
    public Integer getStatusCode() {
        return statusCode;
    }

    private static String concatStrings(String[] messages) {
        if (messages == null || messages.length == 0) {
            return "";
        }

        return java.util.Arrays.stream(messages)
                .filter(msg -> msg != null && !msg.isEmpty())
                .reduce((a, b) -> a + " " + b)
                .orElse("");
    }
}
