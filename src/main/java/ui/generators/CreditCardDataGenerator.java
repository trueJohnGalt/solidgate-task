package ui.generators;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import ui.models.CreditCardData;
import utils.FakerUtils;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CreditCardDataGenerator {

    private static final String VALID_CARD_NUMBER = "4067429974719265";

    public static CreditCardData generateValidCreditCardData() {
        return CreditCardData.builder()
            .cardNumber(VALID_CARD_NUMBER)
            .expiryDate(generateExpiry())
            .cvv(generateCvv())
            .email(FakerUtils.get().internet().emailAddress())
            .build();
    }

    private static String generateExpiry() {
        int month = FakerUtils.get().number().numberBetween(1, 12);
        int year = FakerUtils.get().number().numberBetween(27, 35);
        return String.format("%02d/%d", month, year);
    }

    private static String generateCvv() {
        return String.valueOf(FakerUtils.get().number().numberBetween(100, 999));
    }
}
