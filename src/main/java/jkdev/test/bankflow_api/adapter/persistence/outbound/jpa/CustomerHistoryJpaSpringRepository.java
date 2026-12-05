package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerHistoryJpaSpringRepository extends JpaRepository<CustomerHistoryJpa, UUID> {
}
