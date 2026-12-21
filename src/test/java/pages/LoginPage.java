package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    final SelenideElement usernameInput = $("[placeholder='Username']");
    final SelenideElement passwordInput = $x("//*[@placeholder='Password']");
    final SelenideElement loginButton = $(By.id("login-button"));

    public LoginPage openPage() {
        open("");
        return this;
    }

    public void login() {
        usernameInput.setValue("standard_user");
        passwordInput.sendKeys("secret_sauce");
        loginButton.submit();
    }
}
