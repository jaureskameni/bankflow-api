package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_400_003;

public class InvalidCountryCodeException extends DomainException {

    public InvalidCountryCodeException() {
        super(BANK_FLOW_400_003);
    }
}
