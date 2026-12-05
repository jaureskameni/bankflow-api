package jkdev.test.bankflow_api.domain.customer;

import static jkdev.test.bankflow_api.domain.exception.Constants.COUNTRY_CODE_PATTERN;
import static jkdev.test.bankflow_api.domain.exception.Constants.PHONE_NUMBER_PATTERN;

public record PhoneNumber(String countryCode, String number) {
    public PhoneNumber {
        if (countryCode == null || !countryCode.matches(COUNTRY_CODE_PATTERN)) {
            throw new InvalidCountryCodeException();
        }
        if (number == null || !number.matches(PHONE_NUMBER_PATTERN)) {
            throw new InvalidPhoneNumberException();
        }
    }

    public static PhoneNumber from(String countryCode, String number) {
        return new PhoneNumber(countryCode, number);
    }
}
