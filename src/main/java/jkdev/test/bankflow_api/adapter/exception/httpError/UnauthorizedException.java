package jkdev.test.bankflow_api.adapter.exception.httpError;

import jkdev.test.bankflow_api.domain.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class UnauthorizedException extends HttpException {

    public UnauthorizedException(ErrorCode errorCode) {
        super(errorCode, HttpStatus.UNAUTHORIZED);
    }
}
