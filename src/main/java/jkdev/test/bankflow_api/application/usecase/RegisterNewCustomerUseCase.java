package jkdev.test.bankflow_api.application.usecase;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.domain.customer.Customer;
import jkdev.test.bankflow_api.domain.customer.CustomerUniqueness;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.EmailAddressAlreadyExistsException;
import jkdev.test.bankflow_api.domain.customer.FirstName;
import jkdev.test.bankflow_api.domain.customer.LastName;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import jkdev.test.bankflow_api.domain.customer.PhoneNumberAlreadyExistsException;

import java.util.UUID;

public class RegisterNewCustomerUseCase {

    private final CustomerRepository customerRepository;
    private final CustomerUniqueness customerUniqueness;

    public RegisterNewCustomerUseCase(CustomerRepository customerRepository, CustomerUniqueness customerUniqueness) {
        this.customerRepository = customerRepository;
        this.customerUniqueness = customerUniqueness;
    }

    public UUID execute(Command command){
        this.checkUniqueness(command);
        Customer customer = Customer.of(command.firstName, command.lastName, command.email, command.phoneNumber);
        customerRepository.insert(customer);
        return customer.id();
    }

    private void checkUniqueness(Command command) {
        if (command.email() != null) {
            customerUniqueness.isEmailUnique(command.email(), null);
        }
        if (command.phoneNumber() != null) {
            customerUniqueness.isPhoneNumberUnique(command.phoneNumber(), null);
        }
    }

    public record Command(FirstName firstName, LastName lastName, EmailAddress email, PhoneNumber phoneNumber){}
}
