package jkdev.test.bankflow_api.domain.customer;

import java.util.UUID;

public record CustomerId(UUID value) {
    public static CustomerId generate() {
        return new CustomerId(UUID.randomUUID());
    }

    public static CustomerId from(UUID value) {
        return new CustomerId(value);
    }
}
