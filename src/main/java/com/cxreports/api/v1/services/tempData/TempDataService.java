package com.cxreports.api.v1.services.tempData;

import com.cxreports.api.base.services.api.IApiService;
import com.cxreports.api.v1.models.TemporaryDataCreate;
import com.cxreports.api.v1.models.TemporaryDataResponse;
import com.cxreports.api.v1.services.util.uri.IUriService;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public class TempDataService implements ITempDataService {

    private final IApiService apiService;
    private final IUriService uriService;

    public TempDataService(IApiService apiService, IUriService uriService) {
        this.apiService = apiService;
        this.uriService = uriService;
    }

    @Override
    public CompletableFuture<TemporaryDataResponse> pushTemporaryData(TemporaryDataCreate data, String workspaceId) throws URISyntaxException {
        return apiService.sendPostAsyncJSON(uriService.resolveTempDataPath(workspaceId), data, TemporaryDataResponse.class);
    }
}
