package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_400_004;

public class InvalidPageIndexException extends DomainException {

    public InvalidPageIndexException() {
        super(BANK_FLOW_400_004);
    }
}
