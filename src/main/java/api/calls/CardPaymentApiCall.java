package api.calls;

import static configurations.ConfigurationProvider.API;

import io.restassured.http.Method;

public class CardPaymentApiCall<RESPONSE_DTO> extends ApiCall<RESPONSE_DTO> {

    public CardPaymentApiCall(Method httpMethod, String path, Class<RESPONSE_DTO> responseDto) {
        super(httpMethod, path, responseDto);
    }

    @Override
    protected String getBaseUri() {
        return API.cardPaymentBaseUrl();
    }
}
