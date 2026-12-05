package jkdev.test.bankflow_api.domain.customer.port;

import jkdev.test.bankflow_api.domain.customer.CustomerId;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import org.jspecify.annotations.Nullable;

public interface CustomerUniquenessChecker {
    boolean isEmailUnique(EmailAddress email, @Nullable CustomerId excludedCustomerId);

    boolean isPhoneNumberUnique(PhoneNumber phoneNumber, @Nullable CustomerId excludedCustomerId);
}
