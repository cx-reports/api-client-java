package com.cxreports.api.v1;

import com.cxreports.api.v1.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.time.OffsetDateTime;
import java.util.List;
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
     * Sends an async POST request to render and download the report (PDF or other format).
     *
     * <p>This is the POST counterpart to {@link #downloadPdfAsync(ReportParams)}: the report
     * parameters and data are sent in the request body instead of the query string, which
     * avoids URL length limits when passing large {@code params}/{@code data} payloads.</p>
     *
     * <p>The nonce is not sent, and a {@code tempDataId} is refused because the server doesn't accept it here.
     * Use {@link #exportDocument(WorkspaceKey, ReportKey, ReportExportRequest)} for password protection.</p>
     *
     * @param params the report parameters including workspace, report identification, and query parameters
     * @return a CompletableFuture containing the HTTP response with the document content as a byte array
     * @throws JsonProcessingException if the report parameters cannot be serialized to JSON
     * @throws URISyntaxException      if the export URI is malformed
     */
    CompletableFuture<HttpResponse<byte[]>> exportDocument(ReportParams params) throws JsonProcessingException, URISyntaxException;

    /**
     * Sends an async POST request to render and download the report (PDF or other format).
     *
     * @param workspaceKey the workspace containing the report (null uses default workspace)
     * @param reportKey the report to export
     * @param request the report parameters, data, format and protection options (null exports with the defaults)
     * @return a CompletableFuture containing the HTTP response with the document content as a byte array
     * @throws URISyntaxException if the export URI is malformed
     */
    CompletableFuture<HttpResponse<byte[]>> exportDocument(WorkspaceKey workspaceKey, ReportKey reportKey, ReportExportRequest request) throws URISyntaxException;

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
     * @param type      the report type filter (null or blank retrieves all types)
     * @return a CompletableFuture containing an array of Report objects
     * @throws URISyntaxException if the reports endpoint URI is malformed
     */
    CompletableFuture<Report[]> getReportsAsync(WorkspaceKey workspace, String type) throws URISyntaxException;

    /**
     * Sends an asynchronous GET request to retrieve the pages of a specific report.
     *
     * <p>Each page describes a section of the report and includes its id, name, and
     * {@link com.cxreports.api.v1.models.ReportPageTypeEnum type} (page, subreport, or
     * document-merge). Page ids can be used with the {@code excludePages} option
     * of {@link ExportParams} to omit pages from a generated document.</p>
     *
     * @param workspace the workspace containing the report (null uses the default workspace)
     * @param report    the report to retrieve pages for (by id or report type code)
     * @return a CompletableFuture containing an array of {@link ReportPage} objects
     * @throws URISyntaxException if the report pages endpoint URI is malformed
     */
    CompletableFuture<ReportPage[]> getReportPages(WorkspaceKey workspace, ReportKey report) throws URISyntaxException;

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
     * @param workspaceKey the workspace ID where the export is running
     * @param tempFileId the temporary file ID returned from the export start operation
     * @return a CompletableFuture containing {@link ReportExportStatusResponse} with current status
     * @throws URISyntaxException if the status check endpoint URI is malformed
     */
    CompletableFuture<ReportExportStatusResponse> getExportStatus(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException;

    /**
     * Downloads a completed export file.
     *
     * <p>This method should only be called after confirming that the export
     * status is completed using {@link #getExportStatus}. It retrieves the
     * final exported document as a byte array.</p>
     *
     * @param workspaceKey the workspace ID where the export was completed
     * @param tempFileId the temporary file ID of the completed export
     * @return a CompletableFuture containing the HTTP response with exported file content as byte array
     * @throws URISyntaxException if the download endpoint URI is malformed
     */
    CompletableFuture<HttpResponse<byte[]>> downloadCompletedFile(WorkspaceKey workspaceKey, Integer tempFileId) throws URISyntaxException;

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

    /**
     * Retrieves all themes available in the specified workspace.
     *
     * <p>Each theme has a code, name, and id and can be used as the optional
     * {@code theme} parameter when exporting or generating PDFs (e.g. in
     * {@link ReportQueryParams} or {@link ExportParams}).</p>
     *
     * @param workspaceKey the workspace identifier (ID or code);
     *                     if {@code null}, the default workspace is used
     * @return a CompletableFuture containing an array of {@link Theme} (code, name, id)
     * @throws URISyntaxException if the themes endpoint URI is malformed
     */
    CompletableFuture<Theme[]> getThemes(WorkspaceKey workspaceKey) throws URISyntaxException;

    /**
     * Retrieves all report templates available in the specified workspace.
     *
     * <p>Each template has a code, name, and id and can be used as the optional
     * {@code template} parameter when exporting or generating PDFs (e.g. in
     * {@link ReportQueryParams} or {@link ExportParams}).</p>
     *
     * @param workspaceKey the workspace identifier (ID or code);
     *                     if {@code null}, the default workspace is used
     * @return a CompletableFuture containing an array of {@link ReportTemplate} (code, name, id)
     * @throws URISyntaxException if the templates endpoint URI is malformed
     */
    CompletableFuture<ReportTemplate[]> getReportTemplates(WorkspaceKey workspaceKey) throws URISyntaxException;

    /**
     * Retrieves all jobs available in the specified workspace.
     *
     * <p>This method returns the list of jobs that the authenticated user
     * has access to within the given workspace. Each job includes metadata
     * such as its unique identifier, name, description, code, review requirements,
     * active status, and the timestamp of the last run.</p>
     *
     * <p>This endpoint is commonly used for job discovery, monitoring job
     * activity, and building job selection interfaces.</p>
     *
     * @param workspaceKey the workspace identifier (ID or code);
     *                     if {@code null}, the default workspace is used
     * @return a CompletableFuture containing an array of {@link Job}
     * @throws URISyntaxException if the jobs endpoint URI is malformed
     */
    CompletableFuture<Job[]> getJobs(WorkspaceKey workspaceKey) throws URISyntaxException;

    /**
     * Starts a new job run for the specified job.
     *
     * <p>This method initiates a new execution of a job with the provided
     * parameters and data. The job run executes asynchronously, and this
     * method returns immediately with a job run identifier that can be used
     * to track the execution status.</p>
     *
     * <p>Use {@link #getJobRunStatus} to monitor the progress of the job run.</p>
     *
     * @param params the job parameters containing workspace and job identifiers
     * @param request the job run request containing execution parameters and data
     * @return a CompletableFuture containing {@link JobRun} with the new job run ID
     * @throws URISyntaxException if the job run endpoint URI is malformed
     */
    CompletableFuture<JobRun> startNewJobRun(JobParams params, JobRunRequest request) throws URISyntaxException;

    /**
     * Retrieves the current status of a job run.
     *
     * <p>Use this method to poll the status of a job run started with
     * {@link #startNewJobRun}. The response includes whether the job run
     * has finished, the status of all entries, and detailed information
     * about each entry's execution state.</p>
     *
     * @param params the job parameters containing workspace, job, and job run identifiers
     * @return a CompletableFuture containing {@link JobRunStatus} with current execution status
     * @throws URISyntaxException if the status endpoint URI is malformed
     */
    CompletableFuture<JobRunStatus> getJobRunStatus(JobParams params) throws URISyntaxException;

    /**
     * Generates a consolidated review document for a completed job run.
     *
     * <p>This method creates a review document that consolidates all entries
     * from the specified job run. The document generation is asynchronous,
     * and this method returns a temporary file ID that can be used to check
     * the generation status and download the completed document.</p>
     *
     * <p>Use {@link #getExportStatus} to check when the document is ready,
     * then {@link #downloadCompletedFile} to retrieve it.</p>
     *
     * <p>The request fails if any entry failed to generate, was cancelled or is still being generated.</p>
     *
     * @param params the job parameters containing workspace, job, and job run identifiers
     * @return a CompletableFuture containing {@link AsyncReportGenerationResponse}
     *         with temporary file ID for tracking generation progress
     * @throws URISyntaxException if the generate review document endpoint URI is malformed
     */
    CompletableFuture<AsyncReportGenerationResponse> generateReviewDocument(JobParams params) throws URISyntaxException;

    /**
     * Retrieves the entries of a job run, one page at a time.
     *
     * <p>Requires CxReports 1.30.0 or newer.</p>
     *
     * @param params the job parameters containing workspace, job, and job run identifiers
     * @param status return only entries with one of these statuses: queued, review, completed, failed, cancelled, expired (null returns all)
     * @param failure return only failed entries with one of these failures: generation, delivery, partial-delivery (null returns all)
     * @param offset number of entries to skip (null uses the server default, 0)
     * @param limit number of entries to return, from 1 to 1000 (null uses the server default, 100)
     * @return a CompletableFuture containing {@link JobRunEntries} with the page and the total number of matching entries
     * @throws URISyntaxException if the entries endpoint URI is malformed
     */
    CompletableFuture<JobRunEntries> getJobRunEntries(JobParams params, List<String> status, List<String> failure, Integer offset, Integer limit) throws URISyntaxException;

    /**
     * Cancels a job run.
     *
     * <p>Entries that have not started are skipped. An entry that is being processed is finished first.
     * Requires CxReports 1.29.0 or newer.</p>
     *
     * @param params the job parameters containing workspace, job, and job run identifiers
     * @return a CompletableFuture that completes when the run is cancelled
     * @throws URISyntaxException if the cancel endpoint URI is malformed
     */
    CompletableFuture<Void> cancelJobRun(JobParams params) throws URISyntaxException;

    /**
     * Delivers all undelivered entries of a job run.
     *
     * <p>This is typically the final step for jobs that require review before delivery. The deliveries
     * are queued, and the call returns without waiting for them. It is safe to repeat: entries that
     * were already delivered are not sent again. Entries that wait for review are delivered too, because
     * the call approves them. To retry only some entries, use {@link #jobRunDeliver(JobParams, List)}.</p>
     *
     * <p>Requires CxReports 1.30.0 or newer.</p>
     *
     * @param params the job parameters containing workspace, job, and job run identifiers
     * @return a CompletableFuture containing {@link JobRunDeliverResult} with what was queued and what was skipped
     * @throws URISyntaxException if the delivery endpoint URI is malformed
     */
    CompletableFuture<JobRunDeliverResult> jobRunDeliver(JobParams params) throws URISyntaxException;

    /**
     * Delivers the given entries of a job run. See {@link #jobRunDeliver(JobParams)}.
     *
     * @param params the job parameters containing workspace, job, and job run identifiers
     * @param entryIds ids of the entries to deliver, at most 10000 (null delivers the whole run)
     * @return a CompletableFuture containing {@link JobRunDeliverResult} with what was queued and what was skipped
     * @throws URISyntaxException if the delivery endpoint URI is malformed
     */
    CompletableFuture<JobRunDeliverResult> jobRunDeliver(JobParams params, List<Integer> entryIds) throws URISyntaxException;
}
