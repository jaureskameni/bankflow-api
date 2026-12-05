package jkdev.test.bankflow_api.domain.customer;

import java.util.UUID;

public record CustomerHistoryId(UUID value) {
    public static CustomerHistoryId generate() {
        return new CustomerHistoryId(UUID.randomUUID());
    }

    public static CustomerHistoryId from(UUID value) {
        return new CustomerHistoryId(value);
    }
}
