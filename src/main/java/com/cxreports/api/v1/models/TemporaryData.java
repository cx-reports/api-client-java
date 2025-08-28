package com.cxreports.api.v1.models;

import java.time.OffsetDateTime;
import java.util.Objects;

public class TemporaryData {
    private final int id;
    private final OffsetDateTime expiryDate;

    public TemporaryData(int tempDataId, OffsetDateTime expiryDate) {
        this.id = tempDataId;
        this.expiryDate = Objects.requireNonNull(expiryDate, "Expiry Date cannot be null");
    }

    public int getId() {
        return id;
    }

    public OffsetDateTime getExpiryDate() {
        return expiryDate;
    }
}
