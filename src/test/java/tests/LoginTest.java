package tests;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


    @Test
    public void validLogin() {

        LoginPage loginPage = new LoginPage(driver);

        String username =
                JsonDataReader.getValue(
                        "validLogin",
                        "username"
                );

        String password =
                JsonDataReader.getValue(
                        "validLogin",
                        "password"
                );

        loginPage.login(username, password);

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/dashboard/index"),
                "URL does not contain /dashboard/index"
        );

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard header is not displayed"
        );
    }


    @Test
    public void invalidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        String username =
                JsonDataReader.getValue(
                        "invalidLogin",
                        "username"
                );

        String password =
                JsonDataReader.getValue(
                        "invalidLogin",
                        "password"
                );

        loginPage.login(username, password);

        Assert.assertEquals(
                loginPage.getInvalidCredentialsMessage(),
                "Invalid credentials",
                "Invalid credentials message is incorrect"
        );
    }


    @Test
    public void emptyLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLogin();

        Assert.assertEquals(
                loginPage.getUsernameRequiredMessage(),
                "Required",
                "Username Required message is not displayed"
        );

        Assert.assertEquals(
                loginPage.getPasswordRequiredMessage(),
                "Required",
                "Password Required message is not displayed"
        );
    }
}