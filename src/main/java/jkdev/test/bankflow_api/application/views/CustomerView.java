package jkdev.test.bankflow_api.application.views;

import jkdev.test.bankflow_api.domain.customer.CustomerStatus;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CustomerView(
        UUID id,
        String firstName,
        String lastName,
        String email,
        PhoneNumber phoneNumber,
        LocalDateTime createdAt,
        CustomerStatus status,
        List<CustomerHistoryDTO> historyList
) {
}
