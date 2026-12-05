package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_409_001;

public class EmailAddressAlreadyExistsException extends DomainException {

    public EmailAddressAlreadyExistsException() {
        super(BANK_FLOW_409_001);
    }
}
