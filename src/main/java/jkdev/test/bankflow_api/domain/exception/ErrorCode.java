package jkdev.test.bankflow_api.domain.exception;

/**
 * Catalogue d'erreurs métier.
 * Les {@link #description()} sont pour l'instant en anglais fixe (formation) ;
 * une localisation pourra s'appuyer plus tard sur {@link #code()}.
 */
public interface ErrorCode {

    String code();

    String description();
}
