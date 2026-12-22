package com.cxreports.api.v1;

import com.cxreports.api.exceptions.ApiException;
import com.cxreports.api.v1.models.*;
import com.cxreports.api.v1.services.util.ExportFormat;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

import static org.junit.jupiter.api.Assertions.*;

/** Runs the client against a local HTTP server, so that URLs, bodies and response parsing are covered. */
class CxReportsClientHttpTest {
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final WorkspaceKey WORKSPACE = new WorkspaceKey(1);
    private static final ReportKey REPORT = new ReportKey(3);
    private static final JobParams RUN = new JobParams(WORKSPACE, new JobKey(5), 7);

    private HttpServer server;
    private CxReportsClient client;

    private int responseStatus = 200;
    private String responseType = "application/json";
    private String responseBody = "";

    private volatile String requestLine;
    private volatile String requestBody;

    @BeforeEach
    void startServer() throws Exception {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/", exchange -> {
            requestLine = exchange.getRequestMethod() + " " + exchange.getRequestURI();
            requestBody = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            byte[] body = responseBody.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", responseType);
            exchange.sendResponseHeaders(responseStatus, body.length == 0 ? -1 : body.length);
            if (body.length > 0) exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        client = new CxReportsClient(baseUrl(), "token", 1, null, "Europe/Berlin", HttpClient.newHttpClient());
    }

    @AfterEach
    void stopServer() {
        server.stop(0);
    }

    private String baseUrl() {
        return "http://" + server.getAddress().getAddress().getHostAddress() + ":" + server.getAddress().getPort() + "/sub";
    }

    @Test
    void getJobRunStatus_ReadsNewAndIgnoresUnknownFields() throws Exception {
        responseBody = "{\"finished\":true,\"cancelled\":true,\"entries\":3,\"addedLater\":1,"
                + "\"status\":{\"queued\":0,\"review\":0,\"completed\":0,\"errors\":0,\"cancelled\":2,\"expired\":1}}";

        JobRunStatus status = client.getJobRunStatus(RUN).join();

        assertEquals(new JobRunStatus(true, true, 3, new JobRunEntriesStatus(0, 0, 0, 0, 2, 1)), status);
    }

    @Test
    void exportDocument_AcceptsReportParams() throws Exception {
        responseType = "application/pdf";
        responseBody = "PDF";
        ReportQueryParams query = new ReportQueryParams.Builder()
                .data(JSON.readTree("{\"b\":2}")).nonce("n").timezone("UTC").lang("de").format(ExportFormat.DOCX)
                .includeAttachments(true).theme("DARK").template("INVOICE").accessible(true).build();

        client.exportDocument(new ReportParams(WORKSPACE, REPORT, query)).join();

        assertEquals("POST /sub/api/v1/ws/1/reports/3/pdf", requestLine);
        assertEquals(json("{\"data\":{\"b\":2},\"timezone\":\"UTC\",\"lang\":\"de\",\"format\":\"docx\","
                + "\"includeAttachments\":true,\"theme\":\"DARK\",\"template\":\"INVOICE\",\"accessible\":true}"), json(requestBody));

        client.exportDocument(new ReportParams(WORKSPACE, REPORT, null)).join();

        assertEquals(json("{\"timezone\":\"Europe/Berlin\"}"), json(requestBody));
    }

    @Test
    void jobRunDeliver_ReturnsResult() throws Exception {
        responseBody = "{\"entries\":4,\"queued\":2,\"deliveriesQueued\":3,\"inProgress\":0,\"delivered\":1,"
                + "\"skipped\":{\"generationFailed\":1,\"generating\":0,\"documentsRemoved\":0,\"cancelled\":0}}";

        JobRunDeliverResult result = client.jobRunDeliver(RUN).join();

        assertEquals("POST /sub/api/v1/ws/1/jobs/5/runs/7/deliver", requestLine);
        assertEquals(json("{}"), json(requestBody));
        assertEquals(3, result.getDeliveriesQueued());
        assertEquals(1, result.getSkipped().getGenerationFailed());
        assertNull(result.getMessage());

        client.jobRunDeliver(RUN, List.of(4, 5)).join();

        assertEquals(json("{\"entryIds\":[4,5]}"), json(requestBody));
    }

    @Test
    void dates_AreReadWithAnyFractionLength() throws Exception {
        for (String fraction : List.of("", ".5", ".123456", ".1234567")) {
            String date = "2026-12-22T10:00:00" + fraction + "+00:00";
            responseBody = "{\"tempDataId\":1,\"expiryDate\":\"" + date + "\"}";

            TemporaryDataResponse response = client.pushTemporaryData(JSON.createObjectNode(), null, WORKSPACE).join();

            assertEquals(OffsetDateTime.parse(date).toInstant(), response.getExpiryDate().toInstant());

            responseBody = "[{\"id\":1,\"name\":\"a\",\"lastRunTime\":\"" + date + "\"}]";

            assertEquals(OffsetDateTime.parse(date).toInstant(), client.getJobs(WORKSPACE).join()[0].getLastRunTime().toInstant());
        }
    }

    @Test
    void getExportStatus_ReadsExpiryTimeWithoutOffsetAsUtc() throws Exception {
        for (String expiryTime : List.of("2026-12-22T10:00:00.1234567", "2026-12-22T10:00:00.1234567Z", "2026-12-22T12:00:00.1234567+02:00")) {
            responseBody = "{\"id\":1,\"status\":\"Completed\",\"isReady\":true,\"expiryTime\":\"" + expiryTime + "\"}";

            assertEquals(OffsetDateTime.parse("2026-12-22T10:00:00.1234567Z"), client.getExportStatus(WORKSPACE, 1).join().getExpiryTime());
        }
    }

    @Test
    void documentError_KeepsServerMessageAndStatus() throws Exception {
        responseStatus = 400;
        responseBody = "Unsupported protection: \u017e";

        CompletableFuture<?> call = client.downloadCompletedFile(WORKSPACE, 1);
        ApiException error = (ApiException) assertThrows(CompletionException.class, call::join).getCause();

        assertEquals("HTTP 400: Unsupported protection: \u017e", error.getMessage());
        assertEquals(400, error.getStatusCode());
    }

    private static JsonNode json(String text) throws Exception {
        return JSON.readTree(text);
    }
}
