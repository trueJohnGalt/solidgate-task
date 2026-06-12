package ui.extensions;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static configurations.ConfigurationProvider.UI;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class UiTestExtension implements BeforeAllCallback, AfterEachCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        Configuration.browser = UI.browser();
        Configuration.browserSize = UI.browserSize();
        Configuration.timeout = UI.timeout();
        SelenideLogger.addListener("allure", new AllureSelenide()
            .screenshots(true)
            .savePageSource(false));
    }

    @Override
    public void afterEach(ExtensionContext context) {
        closeWebDriver();
    }
}
