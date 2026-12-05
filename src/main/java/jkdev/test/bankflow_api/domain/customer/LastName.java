package jkdev.test.bankflow_api.domain.customer;

import org.jspecify.annotations.Nullable;

public record LastName(String value) {
    private static final LastName NULL = new LastName(null);

    public static LastName from(@Nullable String value) {
        return value == null ? NULL : new LastName(value);
    }
}
