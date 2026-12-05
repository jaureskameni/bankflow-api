package jkdev.test.bankflow_api.domain.exception;

public class Constants {

    private Constants() {}

    public static final String PHONE_NUMBER_PATTERN = "^\\d{7,15}$";
    public static final String COUNTRY_CODE_PATTERN = "^\\+\\d{1,3}$";

    /**
     * Local part + domain + TLD (ex. user.name@gmail.com).
     * Refuse: ".user@...", ".@-", "a@b" (sans TLD).
     */
    public static final String EMAIL_ADDRESS_PATTERN =
            "^[A-Za-z0-9]+(?:[._+-][A-Za-z0-9]+)*@[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*(?:\\.[A-Za-z]{2,})+$";
}
