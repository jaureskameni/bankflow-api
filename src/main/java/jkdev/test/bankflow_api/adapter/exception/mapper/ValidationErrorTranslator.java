
package jkdev.test.bankflow_api.adapter.exception.mapper;

import org.springframework.stereotype.Component;
import org.springframework.validation.FieldError;

@Component
public class ValidationErrorTranslator {

    public String translate(FieldError error) {
        return switch (error.getCode()) {
            case "NotNull", "NotBlank" -> "This field is required.";
            case "Size" ->  translateSize(error);
            case "Pattern" -> "The field format is invalid.";
            case "Email" -> "The email address is invalid.";
            case null, default -> "Invalid value.";
        };
    }

    private String translateSize(FieldError error) {
        Object[] arguments = error.getArguments();

        if (arguments == null || arguments.length < 3
                || !(arguments[1] instanceof Number maxValue)
                || !(arguments[2] instanceof Number minValue)) {
            return "The field length is invalid.";
        }

        int max = maxValue.intValue();
        int min = minValue.intValue();

        if (min == max) {
            return "The field must contain exactly " + min + " characters.";
        }

        if (min > 0 && max == Integer.MAX_VALUE) {
            return "The field must contain at least " + min + " characters.";
        }

        if (min == 0) {
            return "The field must contain at most " + max + " characters.";
        }

        return "The field must contain between " + min + " and " + max + " characters.";
    }
}
