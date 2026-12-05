package jkdev.test.bankflow_api.domain.customer;

import jkdev.test.bankflow_api.domain.exception.DomainException;

import static jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode.BANK_FLOW_404_002;

public class CustomerNotFoundException extends DomainException {

    public CustomerNotFoundException() {
        super(BANK_FLOW_404_002);
    }
}
