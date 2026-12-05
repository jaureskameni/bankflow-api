package jkdev.test.bankflow_api.domain.customer;

import java.util.List;

public record CustomerHistory(
        CustomerHistoryId id,
        CustomerId customerId,
        CustomerStatus status,
        CreatedAt createdAt
) {
    public static CustomerHistory of(
            CustomerId customerId,
            CustomerStatus status
    ) {
        return new CustomerHistory(
                CustomerHistoryId.generate(),
                customerId,
                status,
                CreatedAt.now()
        );
    }

    public static CustomerHistory reconstitute(CustomerHistoryId id, CustomerId customerId, CustomerStatus customerStatus, CreatedAt createdAt) {
        return new CustomerHistory(
                id,
                customerId,
                customerStatus,
                createdAt
        );
    }
}