package ui.pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

import io.qameta.allure.Step;
import ui.models.CreditCardData;

public class PaymentPage extends BasePage {

    @Step("Fill credit card data")
    public void fillCreditCardData(CreditCardData creditCardData) {
        $("[data-testid='cardNumber']").setValue(creditCardData.getCardNumber());
        $("[data-testid='cardExpiryDate']").setValue(creditCardData.getExpiryDate());
        $("[data-testid='cardCvv']").setValue(creditCardData.getCvv());
        $("[data-testid='charity-email']").setValue(creditCardData.getEmail());
    }

    @Step("Submit payment")
    public void submitPayment() {
        $("[data-testid='submit']").click();
    }

    @Step("Wait for successful payment processing")
    public void waitForSuccessfulPaymentProcessing() {
        $("[data-testid='status-title']").shouldHave(text("Payment successful!"));
    }
}
