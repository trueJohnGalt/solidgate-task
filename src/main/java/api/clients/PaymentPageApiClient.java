package api.clients;

import static io.restassured.http.Method.POST;

import api.calls.PaymentPageApiCall;
import api.models.request.CreatePageRequestDto;
import api.models.response.CreatePageResponseDto;
import io.qameta.allure.Step;

public class PaymentPageApiClient {

    @Step("Create payment page")
    public static CreatePageResponseDto createPaymentPage(CreatePageRequestDto requestBody) {
        return new PaymentPageApiCall<>(POST, "/init", CreatePageResponseDto.class)
            .withAuthentication(requestBody)
            .withBody(requestBody)
            .execute();
    }
}
