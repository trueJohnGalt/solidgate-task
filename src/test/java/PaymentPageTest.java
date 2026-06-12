import static api.constants.OrderStatuses.AUTH_OK;
import static api.generators.CreatePageRequestDtoGenerator.generateCreatePageRequestDto;
import static api.generators.GetOrderStatusRequestDtoGenerator.generateGetOrderStatusRequestDto;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static ui.generators.CreditCardDataGenerator.generateValidCreditCardData;

import api.clients.CardPaymentApiClient;
import api.clients.PaymentPageApiClient;
import api.models.request.CreatePageRequestDto;
import api.models.request.GetOrderStatusRequestDto;
import api.models.response.CreatePageResponseDto;
import api.models.response.GetOrderStatusResponseDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.annotations.UiTest;
import ui.models.CreditCardData;
import ui.pages.PaymentPage;

@UiTest
public class PaymentPageTest {

    @Test
    @DisplayName("Create payment page for an order and successfully process payment")
    void createPaymentPageForAnOrderAndSuccessfullyProcessPayment() {
        CreatePageRequestDto createPageRequest = generateCreatePageRequestDto();
        CreatePageResponseDto createPageResponse =
            PaymentPageApiClient.createPaymentPage(createPageRequest);

        PaymentPage paymentPage = new PaymentPage();
        CreditCardData creditCardData = generateValidCreditCardData();

        paymentPage.openPage(createPageResponse.getUrl());
        paymentPage.fillCreditCardData(creditCardData);
        paymentPage.submitPayment();
        paymentPage.waitForSuccessfulPaymentProcessing();

        GetOrderStatusRequestDto getOrderStatusRequest =
            generateGetOrderStatusRequestDto(createPageRequest.getOrder().getOrderId());
        GetOrderStatusResponseDto getOrderStatusResponse =
            CardPaymentApiClient.getOrderStatus(getOrderStatusRequest);

        assertSoftly(softAssertions -> {
            softAssertions.assertThat(getOrderStatusResponse.getOrder().getAmount())
                .isEqualTo(createPageRequest.getOrder().getAmount());
            softAssertions.assertThat(getOrderStatusResponse.getOrder().getCurrency())
                .isEqualTo(createPageRequest.getOrder().getCurrency());
            softAssertions.assertThat(getOrderStatusResponse.getOrder().getStatus())
                .isEqualTo(AUTH_OK);
        });
    }
}
