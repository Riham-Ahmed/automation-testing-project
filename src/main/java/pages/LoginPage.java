package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {

    private final By usernameField =
            By.name("username");

    private final By passwordField =
            By.name("password");

    private final By loginButton =
            By.cssSelector("button[type='submit']");

    private final By invalidCredentialsMessage =
            By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    private final By usernameRequiredMessage =
            By.xpath("//input[@name='username']/ancestor::div[contains(@class,'oxd-input-group')]//span");

    private final By passwordRequiredMessage =
            By.xpath("//input[@name='password']/ancestor::div[contains(@class,'oxd-input-group')]//span");


    public LoginPage(WebDriver driver) {

        super(driver);
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {

        type(usernameField, username);

        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {

        type(passwordField, password);

        return this;
    }

    @Step("Click Login")
    public void clickLogin() {

        click(loginButton);
    }


    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }


    public String getInvalidCredentialsMessage() {

        return getText(invalidCredentialsMessage);
    }


    public String getUsernameRequiredMessage() {

        return getText(usernameRequiredMessage);
    }


    public String getPasswordRequiredMessage() {

        return getText(passwordRequiredMessage);
    }
}