package jkdev.test.bankflow_api.domain.exception;

/**
 * Codes d'erreur BankFlow.
 * Descriptions en dur (EN) pour la formation — i18n possible plus tard via {@link #code()}.
 */
public enum BankFlowErrorCode implements ErrorCode {

    VALIDATION_ERROR("BANK_FLOW_400_000", "The request is not valid."),
    BANK_FLOW_400_001("BANK_FLOW_400_001", "The email address is invalid."),
    BANK_FLOW_400_002("BANK_FLOW_400_002", "The phone number is invalid."),
    BANK_FLOW_400_003("BANK_FLOW_400_003", "The country code is invalid."),
    BANK_FLOW_400_004("BANK_FLOW_400_004", "The index of the index is invalid."),
    BANK_FLOW_400_005("BANK_FLOW_400_005", "The size of the index is invalid."),
    BANK_FLOW_404_002("BANK_FLOW_404_002", "Customer not found."),
    BANK_FLOW_409_001("BANK_FLOW_409_001", "Email address already exists."),
    BANK_FLOW_409_002("BANK_FLOW_409_002", "Phone number already exists."),
    UNAUTHORIZED("BANK_FLOW_401_001", "Authentication is required."),
    FORBIDDEN("BANK_FLOW_403_001", "You are not allowed to perform this action."),
    RESOURCE_NOT_FOUND("BANK_FLOW_404_001", "The requested resource was not found."),
    CONFLICT("BANK_FLOW_409_001", "The resource already exists or conflicts with the current state."),
    UNEXPECTED("BANK_FLOW_500_001", "An unexpected error occurred.");

    private final String code;
    private final String description;

    BankFlowErrorCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    @Override
    public String code() {
        return code;
    }

    @Override
    public String description() {
        return description;
    }
}
