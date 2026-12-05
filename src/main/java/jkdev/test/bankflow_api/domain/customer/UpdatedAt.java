package jkdev.test.bankflow_api.domain.customer;

import java.time.LocalDateTime;

public record UpdatedAt(LocalDateTime value) {
    public static UpdatedAt now() {
        return new UpdatedAt(LocalDateTime.now());
    }

    public static UpdatedAt from(LocalDateTime value){
        return new UpdatedAt(value);
    }
}
