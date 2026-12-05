package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_400_005;

public class InvalidPageSizeException extends DomainException {

    public InvalidPageSizeException() {
        super(BANK_FLOW_400_005);
    }
}
