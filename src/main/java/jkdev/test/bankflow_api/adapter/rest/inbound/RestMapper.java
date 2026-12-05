package jkdev.test.bankflow_api.adapter.rest.inbound;

import jkdev.test.bankflow.dto.CustomerCreationDTO;
import jkdev.test.bankflow.dto.CustomerDTO;
import jkdev.test.bankflow.dto.CustomerPaginationDTO;
import jkdev.test.bankflow.dto.PhoneNumberDTO;
import jkdev.test.bankflow.dto.UpdateCustomerDTO;
import jkdev.test.bankflow_api.application.usecase.GetAllCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.RegisterNewCustomerUseCase;
import jkdev.test.bankflow_api.application.usecase.UpdateCustomerUseCase;
import jkdev.test.bankflow_api.application.views.CustomerView;
import jkdev.test.bankflow_api.domain.customer.EmailAddress;
import jkdev.test.bankflow_api.domain.customer.FirstName;
import jkdev.test.bankflow_api.domain.customer.LastName;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;
import jkdev.test.bankflow_api.utils.PaginationQueryData;
import org.jspecify.annotations.Nullable;
import org.mapstruct.BeanMapping;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface RestMapper {


    default RegisterNewCustomerUseCase.Command toregisterNewCustomerCommand(CustomerCreationDTO customerCreationDTO) {
        return new RegisterNewCustomerUseCase.Command(
                FirstName.from(customerCreationDTO.getFirstName()),
                LastName.from(customerCreationDTO.getLastName()),
                EmailAddress.from(customerCreationDTO.getEmail()),
                toPhoneNumber(customerCreationDTO.getPhoneNumber())
        );
    }

    default PhoneNumber toPhoneNumber(@Nullable PhoneNumberDTO phoneNumberDTO) {
        if (phoneNumberDTO == null) {
            return null;
        }
        return PhoneNumber.from(phoneNumberDTO.getCountryCode(), phoneNumberDTO.getNumber());
    }

    default CustomerDTO toCustomerDTO(CustomerView customerView) {
        return new CustomerDTO()
                .id(customerView.id())
                .firstName(customerView.firstName())
                .lastName(customerView.lastName())
                .email(customerView.email())
                .createdAt(customerView.createdAt())
                .phoneNumber(toPhoneNumberDTO(customerView.phoneNumber()))
                .status(customerView.status().name())
                .historyList(customerView.historyList().stream().map(this::toCustomerHistoryDTO).toList());
    }

    default jkdev.test.bankflow.dto.CustomerHistoryDTO toCustomerHistoryDTO(
            jkdev.test.bankflow_api.application.views.CustomerHistoryDTO historyView
    ) {
        return new jkdev.test.bankflow.dto.CustomerHistoryDTO()
                .id(historyView.id())
                .status(historyView.status().name())
                .createdAt(historyView.createdAt());
    }

    default PhoneNumberDTO toPhoneNumberDTO(@Nullable PhoneNumber phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        return new PhoneNumberDTO().countryCode(phoneNumber.countryCode()).number(phoneNumber.number());
    }

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "index", source = "page")
    @Mapping(target = "size", source = "size")
    PaginationQueryData toPaginationQueryData(Integer page, Integer size);

    default CustomerPaginationDTO toCustomerPaginationDTO(GetAllCustomerUseCase.Response response){
        return new CustomerPaginationDTO()
                .totalElements(response.totalElements())
                .totalPages(response.totalPages())
                .customers(response.customerViews().stream().map(this::toCustomerDTO).toList());
    }

    default UpdateCustomerUseCase.Command toUpdateCustomerCommand(UpdateCustomerDTO updateCustomerDTO){
        return new UpdateCustomerUseCase.Command(
                FirstName.from(updateCustomerDTO.getFirstName()),
                LastName.from(updateCustomerDTO.getLastName()),
                EmailAddress.from(updateCustomerDTO.getEmail()),
                toPhoneNumber(updateCustomerDTO.getPhoneNumber())
        );
    }
}
