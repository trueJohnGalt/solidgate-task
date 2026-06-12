package api.clients;

import static io.restassured.http.Method.POST;

import api.calls.CardPaymentApiCall;
import api.models.request.GetOrderStatusRequestDto;
import api.models.response.GetOrderStatusResponseDto;
import io.qameta.allure.Step;

public class CardPaymentApiClient {

    @Step("Get order status")
    public static GetOrderStatusResponseDto getOrderStatus(GetOrderStatusRequestDto requestBody) {
        return new CardPaymentApiCall<>(POST, "/status", GetOrderStatusResponseDto.class)
            .withAuthentication(requestBody)
            .withBody(requestBody)
            .execute();
    }
}
