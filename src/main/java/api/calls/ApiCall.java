package api.calls;

import static api.constants.Headers.MERCHANT;
import static api.constants.Headers.SIGNATURE;
import static configurations.ConfigurationProvider.API;
import static configurations.ConfigurationProvider.SECRETS;
import static io.restassured.RestAssured.given;
import static utils.SignatureGenerator.generateSignature;

import api.constants.Headers;
import api.mapper.ObjectMapperFactory;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import java.util.Map;
import java.util.Set;
import org.apache.http.HttpStatus;

public abstract class ApiCall<RESPONSE_DTO> {

    private final RequestSpecBuilder reqBuilder;
    private final Method method;
    private final String path;
    private final Class<RESPONSE_DTO> responseDto;
    private int expectedStatusCode;

    static {
        RestAssured.config = RestAssuredConfig.config()
            .objectMapperConfig(
                ObjectMapperConfig.objectMapperConfig()
                    .jackson2ObjectMapperFactory(
                        (cls, charset) -> ObjectMapperFactory.getInstance()
                    )
            )
            .logConfig(new LogConfig()
                .blacklistHeaders(Set.of(MERCHANT, SIGNATURE)));
    }

    protected ApiCall(Method httpMethod, String path, Class<RESPONSE_DTO> responseDto) {
        this.reqBuilder = new RequestSpecBuilder()
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .setBaseUri(getBaseUri())
            .setBasePath(API.basePath())
            .addFilter(new AllureRestAssured());
        this.method = httpMethod;
        this.path = path;
        this.responseDto = responseDto;
        this.expectedStatusCode = HttpStatus.SC_OK;
    }

    protected abstract String getBaseUri();

    public <BODY> ApiCall<RESPONSE_DTO> withAuthentication(BODY body) {
        return withHeaders(Map.of(
            Headers.MERCHANT, SECRETS.publicKey(),
            Headers.SIGNATURE, generateSignature(body)
        ));
    }

    public ApiCall<RESPONSE_DTO> withAuthentication() {
        return withHeaders(Map.of(
            Headers.MERCHANT, SECRETS.publicKey(),
            Headers.SIGNATURE, generateSignature()
        ));
    }

    public <BODY> ApiCall<RESPONSE_DTO> withBody(BODY body) {
        this.reqBuilder.setBody(body);
        return this;
    }

    public ApiCall<RESPONSE_DTO> withHeaders(Map<String, String> headers) {
        this.reqBuilder.addHeaders(headers);
        return this;
    }

    public ApiCall<RESPONSE_DTO> withExpectedStatusCode(int expectedStatusCode) {
        this.expectedStatusCode = expectedStatusCode;
        return this;
    }

    public RESPONSE_DTO execute() {
        return given()
            .spec(reqBuilder.build())
            .log().all()
            .when()
            .request(method, path)
            .then()
            .log().all()
            .statusCode(expectedStatusCode)
            .extract()
            .as(responseDto);
    }
}
