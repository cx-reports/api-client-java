package com.cxreports.api.v1.services;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.TemporaryDataCreate;
import com.cxreports.api.v1.models.TemporaryDataResponse;
import com.cxreports.api.v1.services.tempData.TempDataService;
import com.cxreports.api.v1.services.util.uri.IUriService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.OffsetDateTime;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TempDataServiceTest {

    @Mock
    private IApiService apiService;

    @Mock
    private IUriService uriService;

    private TempDataService service;

    @BeforeEach
    void setup() {
        service = new TempDataService(apiService, uriService);
    }

    @Test
    void pushTemporaryData_ShouldReturnExpectedResponse()
            throws URISyntaxException {

        String workspaceId = "456";
        TemporaryDataCreate request = mock(TemporaryDataCreate.class);

        URI expectedUri = new URI("https://api.test/workspaces/456/temp-data");

        OffsetDateTime expiry = OffsetDateTime.parse("2026-02-12T10:15:30.000000+00:00");

        TemporaryDataResponse expectedResponse =
                new TemporaryDataResponse(99, expiry);

        when(uriService.resolveTempDataPath(workspaceId)).thenReturn(expectedUri);
        when(apiService.sendPostAsyncJSON(expectedUri, request, TemporaryDataResponse.class))
                .thenReturn(CompletableFuture.completedFuture(expectedResponse));

        TemporaryDataResponse result =
                service.pushTemporaryData(request, workspaceId).join();

        assertEquals(expectedResponse, result);

        verify(uriService).resolveTempDataPath(workspaceId);
        verify(apiService).sendPostAsyncJSON(expectedUri, request, TemporaryDataResponse.class);
        verifyNoMoreInteractions(uriService, apiService);
    }
}
