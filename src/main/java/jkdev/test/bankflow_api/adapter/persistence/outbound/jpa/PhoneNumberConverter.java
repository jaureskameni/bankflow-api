package jkdev.test.bankflow_api.adapter.persistence.outbound.jpa;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import jkdev.test.bankflow_api.domain.customer.PhoneNumber;

@Converter(autoApply = true)
public class PhoneNumberConverter implements AttributeConverter<PhoneNumber, String> {

    @Override
    public String convertToDatabaseColumn(PhoneNumber phoneNumberEntity) {
        if (phoneNumberEntity == null) {
            return null;
        }
        return phoneNumberEntity.countryCode().concat(phoneNumberEntity.number());

    }

    @Override
    public PhoneNumber convertToEntityAttribute(String phoneNumberDatabase) {
        if (phoneNumberDatabase == null) {
            return null;
        }

        return PhoneNumber.from(
                phoneNumberDatabase.substring(0, 4),
                phoneNumberDatabase.substring(4)
        );
    }
}
