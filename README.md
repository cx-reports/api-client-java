# CxReports Java API Client

## Overview

Java client for the CxReports API. It can list workspaces and reports, preview and export reports, upload temporary data, and run jobs.

**Features**

- Authentication with API tokens and nonce tokens
- Asynchronous operations using `CompletableFuture`
- Preview reports by ID or type
- Download reports as PDF, HTML documents, PowerPoint slides, Excel sheets or Word documents (sync and async)
- Fetch workspaces, reports, and report types
- Temporary data storage for report export
- Background document export with status monitoring
- Job management and batch processing workflows
- Job run execution, monitoring, and delivery
- Built-in error handling and URI management
- Timezone support for date/time operations

**Requirements**

- Java 11 or higher
- HTTP Client with set up permissions and certificates

**Installation**

Add the dependency to your project:

**Maven:**
```xml
<dependency>
    <groupId>com.cx-reports</groupId>
    <artifactId>api-client</artifactId>
    <version>0.1.0</version>
</dependency>
```

## Usage

### Initializing the Client
```java
import com.cxreports.api.v1.CxReportsClient;
import java.net.http.HttpClient;
import java.time.Duration;

// Create HTTP client with custom configuration
HttpClient httpClient = HttpClient.newBuilder()
    .connectTimeout(Duration.ofSeconds(10))
    .build();

// Initialize the CxReports client
CxReportsClient client = new CxReportsClient(
    "https://your-cxreports-server.com",  // Server URL, without /api/v1
    "your-personal-access-token",         // Auth Token
    123,                                  // Default Workspace ID
    "DEFAULT_WS",                        // Default Workspace Code
    "UTC",                               // Default Timezone
    httpClient                           // HTTP Client
);
```

Each request times out after 30 seconds. This includes generating a document with `downloadPdfAsync` or `exportDocument`. To allow more time, pass a timeout as the last argument:
```java
CxReportsClient client = new CxReportsClient(
    "https://your-cxreports-server.com", "your-personal-access-token",
    123, "DEFAULT_WS", "UTC", httpClient,
    Duration.ofMinutes(2)
);
```

### Handling errors

An error response completes the returned future with an `ApiException`. It holds the server's message and the HTTP status:
```java
try {
    client.getWorkspacesAsync().get();
} catch (ExecutionException e) {
    if (e.getCause() instanceof ApiException) {
        ApiException error = (ApiException) e.getCause();
        System.out.println(error.getStatusCode() + " " + error.getMessage());
    }
}
```
`getStatusCode()` is null when the error did not come from an error response, for example when a response could not be read.

### Working with the Client

#### Getting reports visible to the authorized user
```java
import com.cxreports.api.v1.models.*;

// Get all reports from default workspace
Report[] allReports = client.getReportsAsync(null, null).get();

// Get reports filtered by report type
WorkspaceKey workspace = new WorkspaceKey(456); // or new WorkspaceKey("WS_CODE")
CompletableFuture<Report[]> filteredReports = client.getReportsAsync(
    workspace,    // Workspace (null for default)
    "invoice"     // Report type filter (null or blank for all types)
);
```

#### Getting report types

Report types represent categories of reports and can be used for report discovery and UI organization.
```java
// Get all report types from default workspace
ReportType[] reportTypes = client.getReportTypes(null).get();

// Get report types from specific workspace
WorkspaceKey workspace = new WorkspaceKey(456);
ReportType[] workspaceTypes = client.getReportTypes(workspace).get();

// Each ReportType includes:
// - code: unique identifier
// - name: human-readable name
// - description: type description
// - defaultReportId, defaultReportName: the default report of the type (may be null)
```

#### Getting report pages
```java
ReportPage[] pages = client.getReportPages(new WorkspaceKey(456), new ReportKey(109)).get();
// Each ReportPage has: id (Integer), name (String), type (PAGE, SUBREPORT or DOCUMENT_MERGE)
```
`ReportKey` takes a report id, or a report type code to use the default report of that type: `new ReportKey(null, "invoice")`.

#### Getting themes and report templates

Themes and report templates can be used as optional `theme` and `template` values when exporting or generating PDFs.
```java
// Get all themes from default workspace
Theme[] themes = client.getThemes(null).get();

// Get themes from specific workspace
Theme[] workspaceThemes = client.getThemes(new WorkspaceKey(456)).get();
// Each Theme has: id (int), code (String), name (String)

// Get all report templates
ReportTemplate[] templates = client.getReportTemplates(null).get();
ReportTemplate[] workspaceTemplates = client.getReportTemplates(new WorkspaceKey("WS_CODE")).get();
// Each ReportTemplate has: id (int), code (String), name (String)
```

#### Report export

The samples use text blocks, which need Java 15 or newer. On older versions, use regular strings.
```java
var objectMapper = new ObjectMapper();

String reportData = """
{
  "sales": [
    { "region": "North America", "quarter": "Q1", "revenue": 1250000, "expenses": 830000 },
    { "region": "Europe", "quarter": "Q1", "revenue": 980000, "expenses": 640000 },
    { "region": "Asia", "quarter": "Q1", "revenue": 1520000, "expenses": 910000 }
  ],
  "totals": {
    "revenue": 3750000,
    "expenses": 2380000,
    "profit": 1370000
  }
}
""";

String reportParams = """
{
  "reportTitle": "Q1 Financial Overview",
  "currency": "USD",
  "preparedBy": "Finance Department",
  "generatedOn": "2024-05-10T14:30:00Z",
  "includeCharts": true
}
""";

// Convert the raw strings to JsonNodes
var dataJson = objectMapper.readTree(reportData);
var paramsJson = objectMapper.readTree(reportParams);

// The data can optionally be pushed to the server, using pushTemporaryData,
// where it will be stored temporarily and can be used as a datasource for the exported reports


var queryParams = new ReportQueryParams.Builder()
                .params(paramsJson)
                .data(dataJson)
                .theme("DARK")      // optional: theme code for export styling
                .template("INVOICE") // optional: report template code
                .accessible(true)    // optional: accessible PDF (PDF/UA-1), requires CxReports 1.27.0 or newer
                .build();

// The download methods return the received HttpResponse<byte[]> and it is up to the user to process it as needed
var pdfResponse = client.downloadPdfAsync(new ReportParams(
                new WorkspaceKey(33),           // Workspace
                new ReportKey(109),             // Report ID
                queryParams
	            )).get();
```

#### Preview and download links

To show a report in an iframe or give a browser a download link, create the URL with a nonce. The browser then doesn't need an access token. A nonce works once, so create a new one for each link:
```java
String nonce = client.createNonceAuthToken().get().getNonce();

ReportParams linkParams = new ReportParams(
    new WorkspaceKey(33),
    new ReportKey(109),
    new ReportQueryParams.Builder().params(paramsJson).nonce(nonce).build()
);

URI previewUrl = client.getReportPreviewUrl(linkParams);
// or, for a download link: client.getReportPdfDownloadUrl(linkParams)
```

#### Export to a specific filetype
```java
var queryParams = new ReportQueryParams.Builder()
                .params(paramsJson)
                .data(dataJson)
                .theme("DARK")           // optional
                .template("INVOICE")     // optional
                .format(ExportFormat.HTML) // or any other supported format
                .build();
```

#### Export with a POST request

`exportDocument` sends the parameters and data in the request body, so large data doesn't run into URL length limits. It can also protect the document with a password:
```java
var request = new ReportExportRequest.Builder()
                .params(paramsJson)
                .data(dataJson)
                .format(ExportFormat.PDF)
                .password("open-sesame")  // optional: PDF, DOCX, XLSX and PPTX
                .allowPrinting(true)      // optional: PDF only
                .allowCopying(false)      // optional: PDF only
                .build();

HttpResponse<byte[]> response = client.exportDocument(
                new WorkspaceKey(33), new ReportKey(109), request).get();
```
The password and permissions require CxReports 1.26.1 or newer, and 1.29.0 for a DOCX, XLSX or PPTX password. Versions before 1.26.1 ignore them and return an unprotected document.

`exportDocument` doesn't take a `tempDataId`. To use temporary data, call `downloadPdfAsync` or `startDocumentExport`.

#### Working with Workspaces
```java
CompletableFuture<Workspace[]> workspaces = client.getWorkspacesAsync();
```

#### Using Temporary Data
```java
String reportData = """
{
  "sales": [
    { "region": "North America", "quarter": "Q1", "revenue": 1250000, "expenses": 830000 },
    { "region": "Europe", "quarter": "Q1", "revenue": 980000, "expenses": 640000 },
    { "region": "Asia", "quarter": "Q1", "revenue": 1520000, "expenses": 910000 }
  ],
  "totals": {
    "revenue": 3750000,
    "expenses": 2380000,
    "profit": 1370000
  }
}
""";

var dataJson = objectMapper.readTree(reportData);
Integer tempDataId = client.pushTemporaryData(
	                 dataJson,
	                 OffsetDateTime.now().plusMinutes(10),  // 10 minute expiration
	                 new WorkspaceKey(33)
	            ).get().getTempDataId();

var queryParams = new ReportQueryParams.Builder()
                .params(paramsJson)
                .tempDataId(tempDataId)
                .build();
```

#### Async document export

This is recommended for larger reports which take a long time to export and can cause a connection timeout.
This way, the export is being prepared in the background and once it is complete, the document can be fetched.

All values in `ExportParams` are optional. `excludePages` takes page ids from `getReportPages`, not page numbers.
```java
WorkspaceKey workspaceKey = new WorkspaceKey(33);
ExportParams params = new ExportParams(
    paramsJson,
    dataJson,
    "en",              // Language
    "Europe/Berlin",   // Timezone
    ExportFormat.PDF,
    false,             // Include attachments
    null,              // Ids of pages to exclude
    null,              // Temporary data id
    "DARK",            // Theme
    "INVOICE"          // Report template
);
params.setAccessible(true);

// 1. Start the export
var response = client.startDocumentExport(workspaceKey, new ReportKey(109), params).get();

// 2. Wait until the status is no longer "InProgress"
ReportExportStatusResponse status;
do {
    Thread.sleep(2000);
    status = client.getExportStatus(workspaceKey, response.getTemporaryFileId()).get();
} while ("InProgress".equals(status.getStatus()));

// 3. Download the document
if (status.isReady()) {
    var documentHttpResponse = client.downloadCompletedFile(workspaceKey, response.getTemporaryFileId()).get();
} else {
    System.out.println("Export failed: " + status.getErrorMessage());
}
```

#### Working with Jobs

Jobs represent batch processing workflows that can generate multiple reports or perform automated tasks. Jobs can optionally require review before final delivery.

##### Listing available jobs
```java
// Get all jobs from default workspace
Job[] jobs = client.getJobs(null).get();

// Get jobs from specific workspace
WorkspaceKey workspace = new WorkspaceKey(456);
Job[] workspaceJobs = client.getJobs(workspace).get();

// Each Job includes:
// - id: unique identifier
// - name: human-readable name
// - code: unique code identifier
// - description: job description
// - reviewRequired: whether review is needed before delivery
// - isActive: whether the job is currently active
// - lastRunTime: timestamp of the most recent execution
```

##### Starting a job run

Execute a job with custom parameters and data:
```java
var objectMapper = new ObjectMapper();

// Prepare job run parameters
String jobRunParams = """
{
  "fiscalYear": 2024,
  "department": "Sales",
  "includeProjections": true
}
""";

String jobRunData = """
{
  "employees": [
    { "id": 101, "name": "John Doe", "email": "john@example.com" },
    { "id": 102, "name": "Jane Smith", "email": "jane@example.com" }
  ]
}
""";

var paramsJson = objectMapper.readTree(jobRunParams);
var dataJson = objectMapper.readTree(jobRunData);

// Create job run request. The optional idempotency key (up to 255 characters) makes it safe to retry:
// repeating the request with the same key returns the run that was already started.
// Requires CxReports 1.30.0 or newer.
JobRunRequest request = new JobRunRequest(paramsJson, dataJson, UUID.randomUUID().toString());

// Start the job run
JobParams jobParams = new JobParams(
    new WorkspaceKey(456),        // Workspace
    new JobKey("MONTHLY_REPORT")  // Job code or ID
);

JobRun jobRun = client.startNewJobRun(jobParams, request).get();
Integer jobRunId = jobRun.getJobRunId();
```

##### Monitoring job run status

Poll the job run status to track progress:
```java
// Add job run ID to params
JobParams statusParams = new JobParams(
    new WorkspaceKey(456),
    new JobKey("MONTHLY_REPORT"),
    jobRunId
);

// Check status
JobRunStatus status = client.getJobRunStatus(statusParams).get();
JobRunEntriesStatus counts = status.getStatus();

if (Boolean.TRUE.equals(status.getCancelled())) {
    System.out.println("Job run was cancelled.");
} else if (status.getFinished()) {
    System.out.println("Job run finished, entries: " + status.getEntries() + ", errors: " + counts.getErrors());
} else if (counts.getQueued() == 0 && counts.getReview() > 0) {
    System.out.println("Job run is waiting for review.");
} else {
    System.out.println("Job run still in progress...");
}
```
`getFinished()` stays false while entries wait for review. Entries are created in the background after the run starts, and until then `getFinished()` is true and `getEntries()` is 0.

##### Listing the entries of a job run

Get the entries of a run with the result of each delivery, for example to find out what failed. Requires CxReports 1.30.0 or newer.
```java
JobRunEntries page = client.getJobRunEntries(
    statusParams,
    List.of("failed", "expired"),  // Statuses (null for all)
    null,                          // Failures: generation, delivery, partial-delivery (null for all)
    0,                             // Offset
    100                            // Limit, up to 1000
).get();

System.out.println("Matching entries: " + page.getTotal());
for (JobRunEntry entry : page.getEntries()) {
    System.out.println(entry.getId() + " " + entry.getStatus() + " " + entry.getFailure());
    for (JobRunEntryDelivery delivery : entry.getDeliveries()) {
        System.out.println("  " + delivery.getType() + " " + delivery.getStatus() + " " + delivery.getMessage());
    }
}
```

##### Cancelling a job run

Entries that have not started are skipped. An entry that is being generated is finished first. Requires CxReports 1.29.0 or newer.
```java
client.cancelJobRun(statusParams).get();
```

##### Generating a review document

For jobs that require review, generate a consolidated document of the entries that wait for review. The request fails if any entry failed to generate, was cancelled or is still being generated:
```java
WorkspaceKey workspace = new WorkspaceKey(456);
JobParams reviewParams = new JobParams(
    workspace,
    new JobKey("MONTHLY_REPORT"),
    jobRunId
);

// Generate review document (asynchronous)
AsyncReportGenerationResponse response = client.generateReviewDocument(reviewParams).get();
Integer tempFileId = response.getTemporaryFileId();

// Poll for completion
ReportExportStatusResponse exportStatus;
do {
    Thread.sleep(2000); // Wait 2 seconds between checks
    exportStatus = client.getExportStatus(workspace, tempFileId).get();
} while ("InProgress".equals(exportStatus.getStatus()));

// Download the completed review document (fails with an ApiException if the generation failed)
HttpResponse<byte[]> documentResponse = client.downloadCompletedFile(workspace, tempFileId).get();
byte[] documentBytes = documentResponse.body();

// Save to file
Files.write(Paths.get("review-document.pdf"), documentBytes);
```

##### Delivering job run results

After reviewing and approving the job run, deliver what is not delivered yet. This also retries failed deliveries. Entries that wait for review are delivered too, because the call approves them. To retry only some entries, pass their ids. The deliveries are queued, and it is safe to repeat the call. Requires CxReports 1.30.0 or newer.
```java
JobParams deliveryParams = new JobParams(
    new WorkspaceKey(456),
    new JobKey("MONTHLY_REPORT"),
    jobRunId
);

JobRunDeliverResult result = client.jobRunDeliver(deliveryParams).get();

System.out.println("Deliveries queued: " + result.getDeliveriesQueued());
System.out.println("Skipped: " + result.getSkipped());
if (result.getMessage() != null) {
    System.out.println(result.getMessage()); // why nothing was queued
}

// Or deliver only some entries, by id
client.jobRunDeliver(deliveryParams, List.of(1001, 1002)).get();
```

##### Complete job workflow example

Here's a complete workflow combining all job operations:
```java
// 1. List available jobs
WorkspaceKey workspace = new WorkspaceKey(456);
Job[] jobs = client.getJobs(workspace).get();
Job targetJob = Arrays.stream(jobs)
    .filter(j -> "MONTHLY_REPORT".equals(j.getCode()))
    .findFirst()
    .orElseThrow();

System.out.println("Starting job: " + targetJob.getName());
System.out.println("Review required: " + targetJob.getReviewRequired());

// 2. Start job run
JobRunRequest request = new JobRunRequest(paramsJson, dataJson);
JobKey jobKey = new JobKey(targetJob.getCode());
JobParams jobParams = new JobParams(workspace, jobKey);
JobRun jobRun = client.startNewJobRun(jobParams, request).get();

// 3. Monitor progress
JobParams statusParams = new JobParams(workspace, jobKey, jobRun.getJobRunId());

JobRunStatus status;
boolean preparing;
boolean waitingForReview;
int checksWithoutEntries = 0;
do {
    Thread.sleep(5000); // Poll every 5 seconds
    status = client.getJobRunStatus(statusParams).get();
    System.out.println("Status: " + status.getStatus());
    // Entries are created in the background, so allow a minute for the first ones to appear
    preparing = status.getEntries() == 0 && ++checksWithoutEntries < 12;
    // A run is not finished while entries wait for review
    waitingForReview = status.getStatus().getQueued() == 0 && status.getStatus().getReview() > 0;
} while (preparing || (!status.getFinished() && !waitingForReview));

// 4. If entries wait for review, generate review document
if (status.getFinished()) {
    // Without review, the run delivers its entries itself
    System.out.println("Run finished, errors: " + status.getStatus().getErrors());
} else if (status.getStatus().getErrors() > 0) {
    // The review document can't be generated when an entry failed to generate
    System.out.println("Some entries failed. Check them with getJobRunEntries before delivering.");
} else {
    AsyncReportGenerationResponse reviewResponse = 
        client.generateReviewDocument(statusParams).get();
    
    // Wait for document generation
    ReportExportStatusResponse exportStatus;
    do {
        Thread.sleep(2000);
        exportStatus = client.getExportStatus(workspace, reviewResponse.getTemporaryFileId()).get();
    } while ("InProgress".equals(exportStatus.getStatus()));
    
    // Download review document
    HttpResponse<byte[]> document = 
        client.downloadCompletedFile(workspace, reviewResponse.getTemporaryFileId()).get();
    Files.write(Paths.get("review.pdf"), document.body());
    
    System.out.println("Review document saved. Please review and approve.");
    
    // After manual review and approval...
    JobRunDeliverResult result = client.jobRunDeliver(statusParams).get();
    System.out.println("Deliveries queued: " + result.getDeliveriesQueued());
}
```

#### Export types

The CxReports API supports exporting reports in multiple formats depending on the use case.  
Choose the format using the `ExportFormat` enum in the `ReportQueryParams`, `ReportExportRequest` or `ExportParams`.

| Format       | Enum Value          | Typical Use Case                                       |
| ------------ | ------------------- | ------------------------------------------------------ |
| PDF          | `ExportFormat.PDF`  | Printable reports, invoices, contracts                 |
| HTML         | `ExportFormat.HTML` | Embedding reports inside a web page or portal          |
| Excel (XLSX) | `ExportFormat.XLSX` | Tabular data for financials, KPIs, or further analysis |
| Word (DOCX)  | `ExportFormat.DOCX` | Narrative reports, proposals, documentation            |
| PowerPoint   | `ExportFormat.PPTX` | Slide-based presentations, board reports               |

## Common Workflows

### Single Report Generation

For generating individual reports on-demand:

1. Prepare report data and parameters
2. Call `downloadPdfAsync()`, or `exportDocument()` for large data or password protection
3. Process the returned `HttpResponse<byte[]>`

### Batch Report Processing with Jobs

For generating multiple reports in a single operation:

1. List available jobs with `getJobs()`
2. Start a job run with `startNewJobRun()`
3. Monitor progress with `getJobRunStatus()`
4. If review is required:
    - Generate review document with `generateReviewDocument()`
    - Download and review the consolidated document
    - Approve and deliver with `jobRunDeliver()`
5. If no review is required, the run delivers its entries itself
6. Find failed entries with `getJobRunEntries()` and retry their deliveries by passing their ids to `jobRunDeliver()`

### Asynchronous Large Report Export

For reports that may timeout due to size or complexity:

1. Start export with `startDocumentExport()`
2. Poll status with `getExportStatus()`
3. Download when complete with `downloadCompletedFile()`

## License

This library is licensed under the [MIT](/LICENCE.md) License.

## Support

For any issues or questions, contact support@cx-reports.com or visit our documentation at https://docs.cx-reports.com.