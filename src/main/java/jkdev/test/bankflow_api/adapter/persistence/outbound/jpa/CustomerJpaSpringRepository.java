package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface CustomerJpaSpringRepository extends JpaRepository<CustomerJpa, UUID> {
    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(PhoneNumber phoneNumber);

    @Query("SELECT COUNT(c) > 0 FROM CustomerJpa c WHERE c.email = :email AND c.id != :customerId")
    boolean existsByEmailAndIdNot(String email, UUID customerId);

    @Query("SELECT COUNT(c) > 0 FROM CustomerJpa c WHERE c.phoneNumber = :phoneNumber AND c.id != :customerId")
    boolean existsByPhoneNumberAndIdNot(PhoneNumber phoneNumber, UUID customerId);

    @EntityGraph(attributePaths = "historyList")
    Optional<CustomerJpa> findAggregateById(UUID id);
}
