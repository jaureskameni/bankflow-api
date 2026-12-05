package jkdev.test.bankflow_api.application.views;

import jkdev.test.bankflow_api.domain.customer.CustomerStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerHistoryDTO(
        UUID id,
        CustomerStatus status,
        LocalDateTime createdAt
) {
}
