package configurations;

import org.aeonbits.owner.Config;

@Config.Sources({
    "system:env",
})
public interface SecretConfiguration extends Config {

    @Key("PUBLIC_KEY")
    String publicKey();

    @Key("SECRET_KEY")
    String secretKey();
}
