package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.application.views.CustomerHistoryDTO;
import jkdev.test.bankflow_api.application.views.CustomerView;
import jkdev.test.bankflow_api.domain.customer.Customer;
import jkdev.test.bankflow_api.domain.customer.CustomerId;
import jkdev.test.bankflow_api.domain.customer.CustomerNotFoundException;
import jkdev.test.bankflow_api.domain.customer.CustomerStatus;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import jkdev.test.bankflow_api.domain.customer.port.CustomerUniquenessChecker;
import jkdev.test.bankflow_api.utils.PaginationQueryData;
import jkdev.test.bankflow_api.utils.PaginationResponseData;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.springframework.data.domain.Sort.Direction.DESC;

public class CustomerJpaRepository implements CustomerRepository, CustomerUniquenessChecker {
    private final CustomerJpaSpringRepository customerJpaSpringRepository;
    private final JpaMapper jpaMapper;

    public CustomerJpaRepository(CustomerJpaSpringRepository customerJpaSpringRepository, JpaMapper jpaMapper) {
        this.customerJpaSpringRepository = customerJpaSpringRepository;
        this.jpaMapper = jpaMapper;
    }


    @Override
    public boolean isEmailUnique(EmailAddress email, @Nullable CustomerId excludedCustomerId) {
        if (excludedCustomerId != null) {
            return !customerJpaSpringRepository.existsByEmailAndIdNot(email.value(), excludedCustomerId.value());
        }
        return !customerJpaSpringRepository.existsByEmail(email.value());
    }

    @Override
    public boolean isPhoneNumberUnique(PhoneNumber phoneNumber, @Nullable CustomerId excludedCustomerId) {
        if (excludedCustomerId != null) {
            return !customerJpaSpringRepository.existsByPhoneNumberAndIdNot(phoneNumber, excludedCustomerId.value());
        }
        return !customerJpaSpringRepository.existsByPhoneNumber(phoneNumber);
    }

    @Override
    public void insert(Customer customer) {
        customerJpaSpringRepository.save(jpaMapper.fromCustomerDomain(customer));
    }

    @Override
    public PaginationResponseData<CustomerView> loadAllasView(PaginationQueryData data) {
        PageRequest pageRequest = PageRequest.of(
                data.index(),
                data.size(),
                Sort.by(DESC, "createdAt").and(Sort.by(DESC, "id"))
        );
        Page<CustomerJpa> pageResponse = customerJpaSpringRepository.findAll(pageRequest);
        return new PaginationResponseData<>(
                pageResponse.getTotalElements(),
                pageResponse.getTotalPages(),
                pageResponse.getContent().stream().map(customer -> toCustomerView(customer, false)).toList()
        );
    }

    @Override
    public CustomerView loadAsView(CustomerId customerId) {
        CustomerJpa customer = customerJpaSpringRepository.findAggregateById(customerId.value())
                .orElseThrow(CustomerNotFoundException::new);
        return toCustomerView(customer, true);
    }

    @Override
    public Customer loadAggregate(CustomerId customerId) {
        return customerJpaSpringRepository.findById(customerId.value())
                .map(jpaMapper::toCustomerDomain)
                .orElseThrow(CustomerNotFoundException::new);
    }

    @Override
    public void update(Customer customer) {
        customerJpaSpringRepository.findById(customer.id()).ifPresentOrElse(
                customerJpa -> {
                    jpaMapper.FromCustomerDomain(customerJpa, customer);
                    customerJpaSpringRepository.save(customerJpa);
                },
                () -> {
                    throw new CustomerNotFoundException();
                }
        );
    }

    private CustomerView toCustomerView(CustomerJpa customer, boolean includeHistory) {
        var history = includeHistory
                ? customer.getHistoryList().stream()
                        .map(item -> new CustomerHistoryDTO(
                                item.getId(),
                                CustomerStatus.valueOf(item.getStatus()),
                                item.getCreatedAt()
                        ))
                        .toList()
                : List.<CustomerHistoryDTO>of();

        return new CustomerView(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getCreatedAt(),
                CustomerStatus.valueOf(customer.getStatus()),
                history
        );
    }

}
