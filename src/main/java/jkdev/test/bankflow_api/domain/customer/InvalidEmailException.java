package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_400_001;

public class InvalidEmailException extends DomainException {

    public InvalidEmailException() {
        super(BANK_FLOW_400_001);
    }
}
