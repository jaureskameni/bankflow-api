package jkdev.test.bankflow_api.adapter.rest.inbound;

import jakarta.validation.Valid;
import jkdev.test.bankflow.api.CustomerApi;
import jkdev.test.bankflow.dto.CreationResponseDTO;
import jkdev.test.bankflow.dto.CustomerCreationDTO;
import jkdev.test.bankflow.dto.CustomerDTO;
import jkdev.test.bankflow.dto.CustomerPaginationDTO;
import jkdev.test.bankflow.dto.UpdateCustomerDTO;
import jkdev.test.bankflow_api.application.usecase.DeactivateCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.GetAllCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.GetCustomerByIdUseCase;
import jkdev.test.bankflow_api.application.usecase.RegisterNewCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.UpdateCustomerUseCase;
import jkdev.test.bankflow_api.domain.customer.CustomerId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public class CustomerController implements CustomerApi {
    private final RegisterNewCustomerUseCase registerNewCustomerUseCase;
    private final GetAllCustomerUseCase getAllCustomerUsecase;
    private final GetCustomerByIdUseCase getCustomerByIdUsecase;
    private final DeactivateCustomerUseCase deactivateCustomerUsecase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final RestMapper restMapper;

    public CustomerController(RegisterNewCustomerUseCase registerNewCustomerUseCase, GetAllCustomerUseCase getAllCustomerUsecase, GetCustomerByIdUseCase getCustomerByIdUsecase, DeactivateCustomerUseCase deactivateCustomerUsecase, UpdateCustomerUseCase updateCustomerUseCase, RestMapper restMapper) {
        this.registerNewCustomerUseCase = registerNewCustomerUseCase;
        this.getAllCustomerUsecase = getAllCustomerUsecase;
        this.getCustomerByIdUsecase = getCustomerByIdUsecase;
        this.deactivateCustomerUsecase = deactivateCustomerUsecase;
        this.updateCustomerUseCase = updateCustomerUseCase;
        this.restMapper = restMapper;
    }


    @Override
    public ResponseEntity<Void> deactivateCustomer(UUID customerId) {
        deactivateCustomerUsecase.execute(CustomerId.from(customerId));
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<CustomerPaginationDTO> getAllCustomers(Integer page, Integer size) {
        var response = getAllCustomerUsecase.execute(restMapper.toPaginationQueryData(page, size));
        return ResponseEntity.status(HttpStatus.OK).body(restMapper.toCustomerPaginationDTO(response));
    }

    @Override
    public ResponseEntity<CustomerDTO> getCustomerById(UUID customerId) {
        var response = getCustomerByIdUsecase.execute(CustomerId.from(customerId));
        return ResponseEntity.status(HttpStatus.OK).body(restMapper.toCustomerDTO(response));
    }

    @Override
    public ResponseEntity<CreationResponseDTO> register(@Valid CustomerCreationDTO customerCreationDTO) {
        UUID newId = registerNewCustomerUseCase.execute(
                restMapper.toregisterNewCustomerCommand(customerCreationDTO)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(new CreationResponseDTO().newId(newId));
    }

    @Override
    public ResponseEntity<Void> updateCustomer(UUID customerId, UpdateCustomerDTO updateCustomerDTO) {
        updateCustomerUseCase.execute(CustomerId.from(customerId), restMapper.toUpdateCustomerCommand(updateCustomerDTO));
        return ResponseEntity.noContent().build();
    }
}
