package jkdev.test.bankflow_api.adapter.exception.httpError;

import jkdev.test.bankflow_api.domain.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class ForbiddenException extends HttpException {

    public ForbiddenException(ErrorCode errorCode) {
        super(errorCode, HttpStatus.FORBIDDEN);
    }
}
