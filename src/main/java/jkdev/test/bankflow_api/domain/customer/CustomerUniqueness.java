package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.customer.port.CustomerUniquenessChecker;
import org.jspecify.annotations.Nullable;

public class CustomerUniqueness {
    private final CustomerUniquenessChecker customerUniquenessChecker;

    public CustomerUniqueness(CustomerUniquenessChecker customerUniquenessChecker) {
        this.customerUniquenessChecker = customerUniquenessChecker;
    }

    public boolean isEmailUnique(EmailAddress email, @Nullable CustomerId excludedCustomerId) {
        if (!customerUniquenessChecker.isEmailUnique(email, excludedCustomerId)) {
            throw new EmailAddressAlreadyExistsException();
        }
        return true;
    }

    public boolean isPhoneNumberUnique(PhoneNumber phoneNumber, @Nullable CustomerId excludedCustomerId) {
        if (!customerUniquenessChecker.isPhoneNumberUnique(phoneNumber, excludedCustomerId)) {
            throw new PhoneNumberAlreadyExistsException();
        }
        return true;
    }
}
