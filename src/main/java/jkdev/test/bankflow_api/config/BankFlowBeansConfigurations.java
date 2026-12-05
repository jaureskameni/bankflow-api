package jkdev.test.bankflow_api.config;

import jkdev.test.bankflow_api.application.port.outbound.CustomerRepository;
import jkdev.test.bankflow_api.application.usecase.DeactivateCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.GetAllCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.GetCustomerByIdUseCase;
import jkdev.test.bankflow_api.application.usecase.RegisterNewCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.UpdateCustomerUseCase;
import jkdev.test.bankflow_api.domain.customer.CustomerUniqueness;
import jkdev.test.bankflow_api.domain.customer.port.CustomerUniquenessChecker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankFlowBeansConfigurations {

    @Bean
    CustomerUniqueness customerUniqueness(CustomerUniquenessChecker customerUniquenessChecker) {
        return new CustomerUniqueness(customerUniquenessChecker);
    }

    @Bean
    RegisterNewCustomerUseCase registerNewCustomerUseCase(CustomerRepository customerRepository, CustomerUniqueness customerUniqueness) {
        return new RegisterNewCustomerUseCase(customerRepository, customerUniqueness);
    }

    @Bean
    GetAllCustomerUseCase getAllCustomerUseCase(CustomerRepository customerRepository) {
        return new GetAllCustomerUseCase(customerRepository);
    }

    @Bean
    GetCustomerByIdUseCase getCustomerByIdUseCase(CustomerRepository customerRepository) {
        return new GetCustomerByIdUseCase(customerRepository);
    }

    @Bean
    UpdateCustomerUseCase updateCustomerUseCase(CustomerRepository customerRepository, CustomerUniqueness customerUniqueness) {
        return new UpdateCustomerUseCase(customerRepository, customerUniqueness);
    }

    @Bean
    DeactivateCustomerUseCase deactivateCustomerUseCase(CustomerRepository customerRepository) {
        return new DeactivateCustomerUseCase(customerRepository);
    }
}
