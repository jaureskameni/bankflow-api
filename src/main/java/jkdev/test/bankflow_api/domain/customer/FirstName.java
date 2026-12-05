package jkdev.test.bankflow_api.domain.customer;

import org.jspecify.annotations.Nullable;

public record FirstName(String value) {
    private static final FirstName NULL = new FirstName(null);
    public static FirstName from(@Nullable String value) {
        return value == null ? NULL : new FirstName(value);
    }
}
