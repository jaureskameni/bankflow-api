package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.domain.customer.port.CustomerUniquenessChecker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JpaBeanConfiguration {

    @Bean
    CustomerRepository customerRepository(
            CustomerJpaSpringRepository customerJpaSpringRepository,
            JpaMapper jpaMapper
    ) {
        return new CustomerJpaRepository(customerJpaSpringRepository, jpaMapper);
    }

    @Bean
    CustomerUniquenessChecker customerUniquenessChecker(
            CustomerJpaSpringRepository customerJpaSpringRepository,
            JpaMapper jpaMapper
    ) {
        return new CustomerJpaRepository(customerJpaSpringRepository, jpaMapper);
    }
}
