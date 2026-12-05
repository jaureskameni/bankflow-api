package jkdev.test.bankflow_api.application.usecase;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.application.views.CustomerView;
import jkdev.test.bankflow_api.domain.customer.Customer;
import jkdev.test.bankflow_api.domain.customer.CustomerId;
import jkdev.test.bankflow_api.domain.customer.CustomerUniqueness;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.FirstName;
import jkdev.test.bankflow_api.domain.customer.LastName;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;

public class UpdateCustomerUseCase {
    private final CustomerRepository customerRepository;
    private final CustomerUniqueness customerUniqueness;

    public UpdateCustomerUseCase(CustomerRepository customerRepository, CustomerUniqueness customerUniqueness) {
        this.customerRepository = customerRepository;
        this.customerUniqueness = customerUniqueness;
    }

    public void execute(CustomerId customerId, Command command) {
        this.checkUniqueness(customerId, command.email(), command.phoneNumber());
        Customer customer = customerRepository.loadAggregate(customerId);
        customer.update(command.firstName(), command.lastName(), command.email(), command.phoneNumber());
        customerRepository.update(customer);
    }

    private void checkUniqueness(CustomerId customerId, EmailAddress email, PhoneNumber phoneNumber) {
        if (email != null) {
            customerUniqueness.isEmailUnique(email, customerId);
        }
        if (phoneNumber != null) {
            customerUniqueness.isPhoneNumberUnique(phoneNumber, customerId);
        }
    }



    public record Command(FirstName firstName, LastName lastName, EmailAddress email, PhoneNumber phoneNumber){}
}
