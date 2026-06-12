package ui.pages;

import static com.codeborne.selenide.Selenide.open;

import io.qameta.allure.Step;

public class BasePage {

    @Step("Open page: {url}")
    public void openPage(String url) {
        open(url);
    }
}
