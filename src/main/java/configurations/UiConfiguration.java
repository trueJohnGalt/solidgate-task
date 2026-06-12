package configurations;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "classpath:configuration.properties"
})
public interface UiConfiguration extends Config {

    @Key("browser")
    String browser();

    @Key("browser.size")
    String browserSize();

    @Key("timeout")
    long timeout();
}
