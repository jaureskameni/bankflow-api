package jkdev.test.bankflow_api.adapter.exception.httpError;

import jkdev.test.bankflow_api.domain.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class BadRequestException extends HttpException {

    public BadRequestException(ErrorCode errorCode) {
        super(errorCode, HttpStatus.BAD_REQUEST);
    }
}
