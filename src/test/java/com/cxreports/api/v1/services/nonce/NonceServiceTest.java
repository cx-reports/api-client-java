package com.cxreports.api.v1.services.nonce;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.NonceToken;
import com.cxreports.api.v1.services.util.uri.IUriService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NonceServiceTest {

    @Mock
    private IApiService apiService;

    @Mock
    private IUriService uriService;

    private NonceService service;

    @BeforeEach
    void setup() {
        service = new NonceService(apiService, uriService);
    }

    @Test
    void createNonceAuthToken_ShouldCallCorrectEndpoint() throws Exception {

        URI expectedUri = new URI("https://api/nonce");
        NonceToken expected = new NonceToken("abc123");

        when(uriService.resolveNoncePath()).thenReturn(expectedUri);
        when(apiService.sendPostAsyncJSON(expectedUri, null, NonceToken.class))
                .thenReturn(CompletableFuture.completedFuture(expected));

        NonceToken result = service.createNonceAuthToken().join();

        assertEquals(expected, result);

        verify(uriService).resolveNoncePath();
        verify(apiService).sendPostAsyncJSON(expectedUri, null, NonceToken.class);
        verifyNoMoreInteractions(uriService, apiService);
    }

    @Test
    void createNonceAuthToken_ShouldPropagateFailure() throws Exception {

        URI expectedUri = new URI("https://api/nonce");
        RuntimeException failure = new RuntimeException("API error");

        when(uriService.resolveNoncePath()).thenReturn(expectedUri);
        when(apiService.sendPostAsyncJSON(expectedUri, null, NonceToken.class))
                .thenReturn(CompletableFuture.failedFuture(failure));

        CompletableFuture<NonceToken> future = service.createNonceAuthToken();

        RuntimeException thrown = assertThrows(RuntimeException.class, future::join);
        assertEquals("API error", thrown.getCause().getMessage());
    }
}
