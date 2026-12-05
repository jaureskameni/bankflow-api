package jkdev.test.bankflow_api.domain.customer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Customer {

    private final CustomerId id;
    private FirstName firstName;
    private LastName lastName;
    private EmailAddress email;
    private PhoneNumber phoneNumber;
    private CustomerStatus status;
    private List<CustomerHistory> historyList;
    private final CreatedAt createdAt;

    Customer(
            CustomerId id,
            FirstName firstName,
            LastName lastName,
            EmailAddress email,
            PhoneNumber phoneNumber,
            CustomerStatus status,
            CreatedAt createdAt,
            List<CustomerHistory> historyList
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.historyList = historyList;
        this.createdAt = createdAt;
    }

    public static Customer of(FirstName firstName, LastName lastName, EmailAddress email, PhoneNumber phoneNumber) {
        Customer customer = new Customer(
                CustomerId.generate(),
                firstName,
                lastName,
                email,
                phoneNumber,
                CustomerStatus.ACTIVE,
                CreatedAt.now(),
                new ArrayList<>());
        customer.historyList.add(CustomerHistory.of(customer.id, customer.status));
        return customer;
    }

    public static Customer reconstitute(CustomerId id, FirstName firstName, LastName lastName, EmailAddress email, PhoneNumber phoneNumber, CustomerStatus status, CreatedAt createdAt, List<CustomerHistory> historyList) {
        return new Customer(
                id,
                firstName,
                lastName,
                email,
                phoneNumber,
                status,
                createdAt,
                historyList
        );
    }

    public UUID id() {
        return id.value();
    }


    public CustomerId getId() {
        return id;
    }

    public FirstName getFirstName() {
        return firstName;
    }

    public LastName getLastName() {
        return lastName;
    }

    public EmailAddress getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public CreatedAt getCreatedAt() {
        return createdAt;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public List<CustomerHistory> getHistoryList() {
        return List.copyOf(historyList);
    }

    public void update(FirstName firstName,
                       LastName lastName,
                       EmailAddress email,
                       PhoneNumber phoneNumber) {
        if (firstName != null && !firstName.equals(this.firstName)) {
            this.firstName = firstName;
        }
        if (lastName != null && !lastName.equals(this.lastName)) {
            this.lastName = lastName;
        }
        if (email != null && !email.equals(this.email)) {
            this.email = email;
        }
        if (phoneNumber != null && !phoneNumber.equals(this.phoneNumber)) {
            this.phoneNumber = phoneNumber;
        }
    }

    public boolean deactivate() {
        if (this.status == CustomerStatus.INACTIVE) {
            return false;
        }

        this.status = CustomerStatus.INACTIVE;

        this.historyList.add(
                CustomerHistory.of(this.id, this.status)
        );
        return true;
    }

    public void addAllCustomerHistory(List<CustomerHistory> customerHistoryDomain) {
        this.historyList.addAll(customerHistoryDomain);
    }
}
