package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_400_002;

public class InvalidPhoneNumberException extends DomainException {

    public InvalidPhoneNumberException() {
        super(BANK_FLOW_400_002);
    }
}
