package jkdev.test.bankflow_api.domain.customer;

import java.time.LocalDateTime;

public record CreatedAt(LocalDateTime value) {
    public static CreatedAt now() {
        return new CreatedAt(LocalDateTime.now());
    }

    public static CreatedAt from(LocalDateTime value){
        return new CreatedAt(value);
    }
}
