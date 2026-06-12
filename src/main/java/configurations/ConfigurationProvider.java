package configurations;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.aeonbits.owner.ConfigFactory;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConfigurationProvider {

    public static final ApiConfiguration API =
        ConfigFactory.create(ApiConfiguration.class);

    public static final UiConfiguration UI =
        ConfigFactory.create(UiConfiguration.class);

    public static final SecretConfiguration SECRETS =
        ConfigFactory.create(SecretConfiguration.class);
}
