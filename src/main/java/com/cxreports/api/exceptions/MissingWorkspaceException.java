package com.cxreports.api.exceptions;

public class MissingWorkspaceException extends ApiException {
    public MissingWorkspaceException() {
        super( "WorkspaceId is missing. Please provide the workspaceId argument or  set the default value in the client configuration.");
    }
}
