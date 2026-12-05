package jkdev.test.bankflow_api.adapter.exception.mapper;

import jkdev.test.bankflow_api.adapter.exception.httpError.BadRequestException;
import jkdev.test.bankflow_api.adapter.exception.httpError.ConflictException;
import jkdev.test.bankflow_api.adapter.exception.httpError.HttpException;
import jkdev.test.bankflow_api.adapter.exception.httpError.InternalServerErrorException;
import jkdev.test.bankflow_api.adapter.exception.httpError.ResourceNotFoundException;
import jkdev.test.bankflow_api.domain.customer.CustomerNotFoundException;
import jkdev.test.bankflow_api.domain.customer.EmailAddressAlreadyExistsException;
import jkdev.test.bankflow_api.domain.customer.InvalidCountryCodeException;
import jkdev.test.bankflow_api.domain.customer.InvalidEmailException;
import jkdev.test.bankflow_api.domain.customer.InvalidPageIndexException;
import jkdev.test.bankflow_api.domain.customer.InvalidPageSizeException;
import jkdev.test.bankflow_api.domain.customer.InvalidPhoneNumberException;
import jkdev.test.bankflow_api.domain.customer.PhoneNumberAlreadyExistsException;
import jkdev.test.bankflow_api.domain.exception.DomainException;
import org.springframework.stereotype.Component;

@Component
public class ExceptionTranslator {

    public HttpException translate(DomainException exception) {
        var errorCode = exception.getErrorCode();
        return switch (exception) {
            case  InvalidEmailException  e -> new BadRequestException(errorCode);
            case  InvalidPhoneNumberException e -> new BadRequestException(errorCode);
            case  InvalidCountryCodeException e -> new BadRequestException(errorCode);
            case  InvalidPageSizeException e -> new BadRequestException(errorCode);
            case  InvalidPageIndexException e -> new BadRequestException(errorCode);
            case  EmailAddressAlreadyExistsException e -> new ConflictException(errorCode);
            case  PhoneNumberAlreadyExistsException e -> new ConflictException(errorCode);
            case  CustomerNotFoundException e -> new ResourceNotFoundException(errorCode);
            default -> new InternalServerErrorException(errorCode);
        };
    }
}
