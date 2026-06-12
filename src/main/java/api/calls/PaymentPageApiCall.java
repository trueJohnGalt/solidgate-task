package api.calls;

import static configurations.ConfigurationProvider.API;

import io.restassured.http.Method;

public class PaymentPageApiCall<RESPONSE_DTO> extends ApiCall<RESPONSE_DTO> {

    public PaymentPageApiCall(Method httpMethod, String path, Class<RESPONSE_DTO> responseDto) {
        super(httpMethod, path, responseDto);
    }

    @Override
    protected String getBaseUri() {
        return API.paymentPageBaseUrl();
    }
}
