# CxReports Java API Client

## Overview

The CxReports Java API Client provides a comprehensive, easy-to-use interface for interacting with the CxReports API. This library allows developers to preview reports, download reports as PDFs, manage workspaces, handle temporary data, and perform asynchronous document exports with full Java 11+ support.

**Features**

- Authentication with API tokens and nonce tokens
- Asynchronous operations using `CompletableFuture`
- Preview reports by ID or type
- Download reports as PDF, HTML documents, PowerPoint slides, Excel sheets or Word documents (sync and async)
- Fetch workspaces and reports
- Temporary data storage for report export
- Background document export with status monitoring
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
    <groupId>com.cxreports</groupId>
    <artifactId>api-client</artifactId>
    <version>1.0.0</version>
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
    "https://your-cxreports-server.com",  // Base URL
    "your-personal-access-token",         // Auth Token
    123,                                  // Default Workspace ID
    "DEFAULT_WS",                        // Default Workspace Code
    "UTC",                               // Default Timezone
    httpClient                           // HTTP Client
);
```

### Working with the Client

#### Getting reports visible to the authorized user

```java
import com.cxreports.api.v1.models.*;

// Get all reports from default workspace
Report[] allReports = client.getReportsAsync(null, null, null, null).get();

// Get reports with filters
WorkspaceKey workspace = new WorkspaceKey(456); // or new WorkspaceKey("WS_CODE")
CompletableFuture<Report[]> filteredReports = client.getReportsAsync(
    workspace,    // Workspace (null for default)
    "invoice",    // Report type filter
    10,          // Limit
    0            // Offset
);
```

#### Report export

```java
var objectMapper = ObjectMapperUtility.getInstance();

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

// Create a nonce token if generating a download link that will be accessed 
// from an unauthorized client or sending a preview url to an iframe
String nonce = client.createNonceAuthToken().get().getNonce();


// The data can optionally be pushed to the server, using the tempDataService,  
// where it will be stored temporarily and can be used as a datasource for the exported reports


var queryParams = new ReportQueryParams.Builder()
                .params(paramsNode)
                .data(dataNode)
                .nonce(nonce) //optional
                .build();

// The download methods return the received HttpResponse<byte[]> and it is up to the user to process it as needed
var pdfResponse = client.downloadPdfAsync(new ReportParams(
                new WorkspaceKey(33),           // Workspace
                new ReportKey(109),             // Report template ID
                queryParams
	            )).get();

```

#### Export to a specific filetype

```java
var queryParams = new ReportQueryParams.Builder()
                .params(paramsNode)
                .data(dataNode)
                ...
                .format(ExportFormat.HTML) // or any other supported format
                ...
                .build();
```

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
	                 dataNode,
	                 OffsetDateTime.now().plusMinutes(10),  // 10 minute expiration
	                 new WorkspaceKey(33)
	            ).get().getTempDataId();

var queryParams = new ReportQueryParams.Builder()
                .params(paramsNode)
                .tempDataId(tempDataId)
                .build();

```

#### Async document export

This is recommended for larger reports which take a long time to export and can cause a connection timeout.
This way, the export is being prepared in the background and once it is complete, the document can be fetched.

```java
// 1. Start the export with the configured parameters, workspace and report info
var response =  client.startDocumentExport(workspaceKey, reportKey, params).get();

// 2. Check the export status
var status = client.getExportStatus(workspaceId, response.tempFileId).get();

// 3. If the status returns `completed` you can fetch the document
var documentHttpResponse = client.downloadCompletedFile(workspaceId, tempFileId).get();
```

#### Export types

The CxReports API supports exporting reports in multiple formats depending on the use case.  
Choose the format using the `ExportFormat` enum in the `ReportQueryParams`.

| Format       | Enum Value          | Typical Use Case                                       |
| ------------ | ------------------- | ------------------------------------------------------ |
| PDF          | `ExportFormat.PDF`  | Printable reports, invoices, contracts                 |
| HTML         | `ExportFormat.HTML` | Embedding reports inside a web page or portal          |
| Excel (XLSX) | `ExportFormat.XLSX` | Tabular data for financials, KPIs, or further analysis |
| Word (DOCX)  | `ExportFormat.DOCX` | Narrative reports, proposals, documentation            |
| PowerPoint   | `ExportFormat.PPTX` | Slide-based presentations, board reports               |

## License

This library is licensed under the [MIT](/LICENCE.md) License.

## Support

For any issues or questions, contact support@cx-reports.com or visit our documentation at https://docs.cxreports.com.
