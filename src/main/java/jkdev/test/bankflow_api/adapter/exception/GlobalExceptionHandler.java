package jkdev.test.bankflow_api.adapter.exception;

import jkdev.test.bankflow_api.adapter.exception.httpError.HttpException;
import jkdev.test.bankflow_api.adapter.exception.mapper.ExceptionTranslator;
import jkdev.test.bankflow_api.adapter.exception.mapper.ValidationErrorTranslator;
import jkdev.test.bankflow_api.domain.exception.BankFlowErrorCode;
import jkdev.test.bankflow_api.domain.exception.DomainException;
import jkdev.test.bankflow_api.domain.exception.ErrorCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private final ExceptionTranslator exceptionTranslator;

    private final ValidationErrorTranslator validationErrorTranslator;

    public GlobalExceptionHandler(ExceptionTranslator exceptionTranslator, ValidationErrorTranslator validationErrorTranslator) {
        this.exceptionTranslator = exceptionTranslator;
        this.validationErrorTranslator = validationErrorTranslator;
    }

    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleDomainException(DomainException exception) {
        return toProblemDetail(exceptionTranslator.translate(exception));
    }

    @ExceptionHandler(HttpException.class)
    public ProblemDetail handleHttpException(HttpException exception) {
        return toProblemDetail(exception);
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpectedException(Exception exception) {
        log.error("Unexpected exception occurred", exception);
        return toProblemDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                BankFlowErrorCode.UNEXPECTED
        );
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            @NonNull MethodArgumentNotValidException ex,
            @NonNull HttpHeaders headers,
            @NonNull HttpStatusCode status,
            @NonNull WebRequest request
    ) {
        ProblemDetail problem = toProblemDetail(status, BankFlowErrorCode.VALIDATION_ERROR);
        problem.setProperty("errors", toValidationErrors(ex.getBindingResult().getFieldErrors()));
        return ResponseEntity.status(status).body(problem);
    }

    private ProblemDetail toProblemDetail(HttpException exception) {
        return toProblemDetail(exception.getHttpStatus(), exception.getErrorCode());
    }

    private ProblemDetail toProblemDetail(HttpStatusCode status, ErrorCode errorCode) {
        log.warn("Handled problem: status={}, errorCode={}", status.value(), errorCode.code());

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, errorCode.description());
        problem.setProperty("errorCode", errorCode.code());
        return problem;
    }

    private List<Map<String, String>> toValidationErrors(List<FieldError> fieldErrors) {
        return fieldErrors.stream()
                .map(this::toValidationError)
                .toList();
    }

    private Map<String, String> toValidationError(FieldError fieldError) {
        log.info("Field: {}", fieldError.getField());
        log.info("Code: {}", fieldError.getCode());
        log.info("Arguments: {}", Arrays.toString(fieldError.getArguments()));
        log.info("Rejected value: {}", fieldError.getRejectedValue());
        Map<String, String> error = new LinkedHashMap<>();

        error.put("pointer", "#/" + fieldError.getField().replace('.', '/'));
        error.put("detail", validationErrorTranslator.translate(fieldError));

        return error;
    }
}
