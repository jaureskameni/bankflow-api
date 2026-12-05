package jkdev.test.bankflow_api.application.usecase;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.application.views.CustomerView;
import jkdev.test.bankflow_api.domain.customer.CustomerId;

public class GetCustomerByIdUseCase {
    private final CustomerRepository customerRepository;

    public GetCustomerByIdUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerView execute(CustomerId customerId) {
        return customerRepository.loadAsView(customerId);
    }
}
