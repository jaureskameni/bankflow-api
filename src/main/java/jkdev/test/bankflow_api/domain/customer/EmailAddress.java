package jkdev.test.bankflow_api.domain.customer;

import org.jspecify.annotations.Nullable;

import static jkdev.test.bankflow_api.domain.exception.Constants.EMAIL_ADDRESS_PATTERN;

public record EmailAddress(String value) {
    public EmailAddress {
        if (value == null || !value.matches(EMAIL_ADDRESS_PATTERN)) {
            throw new InvalidEmailException();
        }
    }
    public static EmailAddress from(@Nullable String value) {
        return new EmailAddress(value);
    }
}
