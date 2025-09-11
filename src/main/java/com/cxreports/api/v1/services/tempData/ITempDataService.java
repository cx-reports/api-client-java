package com.cxreports.api.v1.services.tempData;

import com.cxreports.api.v1.models.TemporaryDataCreate;
import com.cxreports.api.v1.models.TemporaryDataResponse;

import java.net.URISyntaxException;
import java.util.concurrent.CompletableFuture;

public interface ITempDataService {

    CompletableFuture<TemporaryDataResponse> pushTemporaryData(TemporaryDataCreate data, String workspaceId) throws URISyntaxException;
}
