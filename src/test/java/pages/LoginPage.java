package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;
import static pages.NewProjectPage.btnCreate;

public class LoginPage extends BasePage {

    private final SelenideElement
            emailField = $(byName("email")),
            passwordField = $(byName("password")),
            btnLogin = $x("//span[text()='Sign in']"),
            shadowOpenCookieWindow = $(shadowCss("#accept", "#usercentrics-cmp-ui"));

    public void authorization(String user, String password) {
        open("https://app.qase.io/login");
        if (shadowOpenCookieWindow.exists()) {
            shadowOpenCookieWindow.click();
        }
        emailField.setValue(user);
        passwordField.setValue(password);
        btnLogin.click();
        btnLogin.shouldNotBe(visible);
        btnCreate.shouldBe(enabled);
    }
}
