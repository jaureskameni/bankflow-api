package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jkdev.test.bankflow_api.domain.customer.CreatedAt;
import jkdev.test.bankflow_api.domain.customer.Customer;
import jkdev.test.bankflow_api.domain.customer.CustomerHistory;
import jkdev.test.bankflow_api.domain.customer.CustomerHistoryId;
import jkdev.test.bankflow_api.domain.customer.CustomerId;
import jkdev.test.bankflow_api.domain.customer.CustomerStatus;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.FirstName;
import jkdev.test.bankflow_api.domain.customer.LastName;
import org.mapstruct.AfterMapping;
import org.mapstruct.BeanMapping;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Mapper(componentModel = "spring",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface JpaMapper {

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "customer.id.value")
    @Mapping(target = "firstName", source = "customer.firstName.value")
    @Mapping(target = "lastName", source = "customer.lastName.value")
    @Mapping(target = "email", source = "customer.email.value")
    @Mapping(target = "status", source = "customer.status")
    @Mapping(target = "phoneNumber", source = "customer.phoneNumber")
    @Mapping(target = "createdAt", source = "customer.createdAt.value")
    @Mapping(target = "historyList", ignore = true)
    CustomerJpa fromCustomerDomain(Customer customer);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "customer.id.value")
    @Mapping(target = "firstName", source = "customer.firstName.value")
    @Mapping(target = "lastName", source = "customer.lastName.value")
    @Mapping(target = "email", source = "customer.email.value")
    @Mapping(target = "status", source = "customer.status")
    @Mapping(target = "phoneNumber", source = "customer.phoneNumber")
    @Mapping(target = "createdAt", source = "customer.createdAt.value")
    @Mapping(target = "historyList", ignore = true)
    void FromCustomerDomain(@MappingTarget CustomerJpa customerJpa, Customer customer);


    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "customerHistory.id.value")
    @Mapping(target = "status", source = "customerHistory.status")
    @Mapping(target = "createdAt", source = "customerHistory.createdAt.value")
    @Mapping(target = "customerJpa", ignore = true)
    CustomerHistoryJpa fromCustomerHistoryDomain(CustomerHistory customerHistory);


    default Customer toCustomerDomain(CustomerJpa customerJpa) {
        Customer customer = Customer.reconstitute(
                CustomerId.from(customerJpa.getId()),
                FirstName.from(customerJpa.getFirstName()),
                LastName.from(customerJpa.getLastName()),
                EmailAddress.from(customerJpa.getEmail()),
                customerJpa.getPhoneNumber(),
                CustomerStatus.valueOf(customerJpa.getStatus()),
                CreatedAt.from(customerJpa.getCreatedAt()),
                new ArrayList<>());
        customer.addAllCustomerHistory(this.toCustomerHistoryDomain(customer.getId(), customerJpa.getHistoryList()));
        return customer;
    }

    default List<CustomerHistory> toCustomerHistoryDomain(CustomerId id, List<CustomerHistoryJpa> customerHistoryJpa) {
        return customerHistoryJpa.stream()
                .map(customerHistoryJpa1 -> CustomerHistory.reconstitute(
                        CustomerHistoryId.from(customerHistoryJpa1.getId()),
                        id,
                        CustomerStatus.valueOf(customerHistoryJpa1.getStatus()),
                        CreatedAt.from(customerHistoryJpa1.getCreatedAt())
                ))
                .toList();
    }



    @AfterMapping
    default void attachCustomerHistory(Customer customer, @MappingTarget CustomerJpa customerJpa) {
        Set<UUID> existingHistoryIds = new HashSet<>();
        customerJpa.getHistoryList().forEach(history -> existingHistoryIds.add(history.getId()));

        customer.getHistoryList().stream()
                .filter(history -> existingHistoryIds.add(history.id().value()))
                .map(this::fromCustomerHistoryDomain)
                .forEach(customerJpa::addHistory);
    }
}
