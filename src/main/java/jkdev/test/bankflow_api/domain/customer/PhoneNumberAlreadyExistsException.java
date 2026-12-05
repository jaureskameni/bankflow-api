package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_409_002;

public class PhoneNumberAlreadyExistsException extends DomainException {

    public PhoneNumberAlreadyExistsException() {
        super(BANK_FLOW_409_002);
    }
}
