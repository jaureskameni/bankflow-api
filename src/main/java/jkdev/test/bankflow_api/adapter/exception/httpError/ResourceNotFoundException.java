package jkdev.test.bankflow_api.adapter.exception.httpError;

import jkdev.test.bankflow_api.domain.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends HttpException {

    public ResourceNotFoundException(ErrorCode errorCode) {
        super(errorCode, HttpStatus.NOT_FOUND);
    }
}
