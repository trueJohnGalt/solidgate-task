package ui.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreditCardData {

    private String cardNumber;
    private String expiryDate;
    private String cvv;
    private String email;
}
