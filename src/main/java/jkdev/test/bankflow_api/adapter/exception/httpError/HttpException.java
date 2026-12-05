package jkdev.test.bankflow_api.adapter.exception.httpError;

import jkdev.test.bankflow_api.domain.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public abstract class HttpException extends RuntimeException {

    private final ErrorCode errorCode;
    private final HttpStatus httpStatus;

    protected HttpException(ErrorCode errorCode, HttpStatus httpStatus) {
        super(errorCode.description());
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
