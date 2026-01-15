package com.cxreports.api.v1;

import com.cxreports.api.v1.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.util.concurrent.CompletableFuture;

public interface IClient {
    /**
     * Creates a new nonce authentication token.
     *
     * <p>Nonce tokens are temporary, single-use authentication tokens
     * that convert to a cookie and can be used for authentication in iframes</p>
     *
     * @return a CompletableFuture containing the generated NonceToken
     * @throws URISyntaxException if the nonce endpoint URI is malformed
     */
    CompletableFuture<NonceToken> createNonceAuthToken() throws URISyntaxException;

    /**
     * Sends an async GET request to download the report in PDF format.
     *
     * <p>This method initiates the download of a report in PDF format based on the
     * provided parameters. The operation is performed asynchronously and returns
     * the PDF content as a byte array.</p>
     *
     * @param params the report parameters including workspace, report identification, and query parameters
     * @return a CompletableFuture containing the HTTP response with PDF content as byte array
     * @throws JsonProcessingException if the report parameters cannot be serialized to JSON
     * @throws URISyntaxException      if the download URI is malformed
     */
    CompletableFuture<HttpResponse<byte[]>> downloadPdfAsync(ReportParams params) throws JsonProcessingException, URISyntaxException;

    /**
     * Pushes temporary data to the specified workspace.
     *
     * <p>Temporary data is stored with an expiration time and is used for report generation, by providing the temporaryDataId, returned by this method, to the PDF download method.
     * The data will be automatically cleaned up after the expiration time.</p>
     *
     * @param content      the JSON content to store temporarily
     * @param expires      the expiration date and time for the temporary data
     * @param workspaceKey the workspace identifier where the data should be stored (null uses default workspace)
     * @return a CompletableFuture containing the {@link TemporaryDataResponse} with storage details
     * @throws URISyntaxException if the temporary data endpoint URI is malformed
     */
    CompletableFuture<TemporaryDataResponse> pushTemporaryData(JsonNode content, OffsetDateTime expires, WorkspaceKey workspaceKey) throws URISyntaxException;

    /**
     * Sends an asynchronous GET request to retrieve all reports in the specified workspace, available to the user.
     *
     * <p>This method supports pagination and filtering by report type. Results are
     * returned in an array format and can be limited and offset for efficient
     * data retrieval.</p>
     *
     * @param workspace the workspace to retrieve reports from (null uses the provided default workspace)
     * @param type      the report type filter (null retrieves all types)
     * @param limit     the maximum number of reports to return (null for no limit)
     * @param offset    the number of reports to skip for pagination (null for no offset)
     * @return a CompletableFuture containing an array of Report objects
     * @throws URISyntaxException if the reports endpoint URI is malformed
     */
    CompletableFuture<Report[]> getReportsAsync(WorkspaceKey workspace, String type, Integer limit, Integer offset) throws URISyntaxException;

    /**
     * Sends an asynchronous GET request to retrieve all workspaces available to the user.
     *
     * <p>Returns a list of all workspaces that the authenticated user has access to.
     * This is useful for workspace discovery and selection in user interfaces.</p>
     *
     * @return a CompletableFuture containing an array of Workspace objects
     * @throws URISyntaxException if the workspaces endpoint URI is malformed
     */
    CompletableFuture<Workspace[]> getWorkspacesAsync() throws URISyntaxException;

    /**
     * Generates a direct download URL for a PDF report.
     *
     * <p>This method creates a URL that can be used to directly download a PDF
     * report without additional API calls. The URL includes all necessary
     * parameters and authentication information.</p>
     *
     * @param params the report parameters including workspace, report identification, and query parameters
     * @return a URI that can be used to download the PDF report
     * @throws JsonProcessingException if the report parameters cannot be serialized to JSON
     * @throws URISyntaxException      if the generated URI is malformed
     * @implNote to make the download link functional in a client that hasn't been authorized, provide a generated {@link NonceToken} in the {@link ReportQueryParams}
     */
    URI getReportPdfDownloadUrl(ReportParams params) throws JsonProcessingException, URISyntaxException;

    /**
     * Generates a preview URL for a report.
     *
     * <p>The preview URL allows viewing the report in a web browser or embedded
     * viewer without downloading it. This is useful for report previews in
     * user interfaces.</p>
     *
     * @param params the report parameters including workspace, report identification, and query parameters
     * @return a URI that can be used to preview the report
     * @throws JsonProcessingException if the report parameters cannot be serialized to JSON
     * @throws URISyntaxException if the generated URI is malformed
     * @implNote to make the download link functional in a client that hasn't been authorized, provide a generated {@link NonceToken} in the {@link ReportQueryParams}
     */
    URI getReportPreviewUrl(ReportParams params) throws JsonProcessingException, URISyntaxException;

    /**
     * Starts an asynchronous document export process.
     *
     * <p>This method initiates an export operation that processes
     * the report in the background. The returned response contains information
     * needed to check the export status and download the completed file once completed.</p>
     *
     * @param workspaceKey the workspace containing the report (null uses default workspace)
     * @param reportKey the report to export
     * @param params the export parameters including format, options, and filters
     * @return a CompletableFuture containing {@link AsyncExportResponse} with export job details
     * @throws URISyntaxException if the export endpoint URI is malformed
     */
    CompletableFuture<AsyncExportResponse> startDocumentExport(WorkspaceKey workspaceKey, ReportKey reportKey, ExportParams params) throws URISyntaxException;

    /**
     * Checks the status of an asynchronous export operation.
     *
     * <p>Use this method to poll the status of an export job started with
     * {@link #startDocumentExport}. The response indicates whether the export
     * is still processing, completed successfully, or failed.</p>
     *
     * @param workspaceId the workspace ID where the export is running
     * @param tempFileId the temporary file ID returned from the export start operation
     * @return a CompletableFuture containing {@link ReportExportStatusResponse} with current status
     * @throws URISyntaxException if the status check endpoint URI is malformed
     */
    CompletableFuture<ReportExportStatusResponse> getExportStatus(String workspaceId, Integer tempFileId) throws URISyntaxException;

    /**
     * Downloads a completed export file.
     *
     * <p>This method should only be called after confirming that the export
     * status is completed using {@link #getExportStatus}. It retrieves the
     * final exported document as a byte array.</p>
     *
     * @param workspaceId the workspace ID where the export was completed
     * @param tempFileId the temporary file ID of the completed export
     * @return a CompletableFuture containing the HTTP response with exported file content as byte array
     * @throws URISyntaxException if the download endpoint URI is malformed
     */
    CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(String workspaceId, Integer tempFileId) throws URISyntaxException;

    /**
     * Retrieves all report types available in the specified workspace.
     *
     * <p>This method returns the list of report types that the authenticated user
     * has access to within the given workspace. Each report type describes a
     * category of reports and includes metadata such as its unique code,
     * human-readable name, description, and default report information.</p>
     *
     * <p>This endpoint is commonly used for report discovery, UI selection,
     * and to determine default reports associated with each report type.</p>
     *
     * @param workspaceKey the workspace identifier (ID or code);
     *                     if {@code null}, the default workspace is used
     * @return a CompletableFuture containing an array of {@link ReportType}
     * @throws URISyntaxException if the report types endpoint URI is malformed
     */
    CompletableFuture<ReportType[]> getReportTypes(WorkspaceKey workspaceKey) throws URISyntaxException, JsonProcessingException;
}
