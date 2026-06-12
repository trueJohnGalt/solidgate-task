package configurations;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "classpath:configuration.properties"
})
public interface ApiConfiguration extends Config {

    @Key("payment.page.base.url")
    String paymentPageBaseUrl();

    @Key("card.payment.base.url")
    String cardPaymentBaseUrl();

    @Key("base.path")
    @DefaultValue("/api/v1")
    String basePath();
}
