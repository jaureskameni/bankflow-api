package jkdev.test.bankflow_api.application.usecase;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.domain.customer.Customer;
import jkdev.test.bankflow_api.domain.customer.CustomerId;

public class DeactivateCustomerUseCase {
    private final CustomerRepository customerRepository;

    public DeactivateCustomerUseCase(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void execute(CustomerId customerId) {
        Customer customer = customerRepository.loadAggregate(customerId);
        if (customer.deactivate()) {
            customerRepository.update(customer);
        }
    }
}
