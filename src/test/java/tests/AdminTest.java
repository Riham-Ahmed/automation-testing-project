package tests;
import pages.LoginPage;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import utils.JsonDataReader;

public class AdminTest extends BaseTest {

    private void login() {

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
    }

    @Test
    public void verifyAddUserPage() {

        login();

        AdminPage adminPage =
                new AdminPage(driver);

        adminPage.clickAdmin();

        adminPage.clickAdd();

        Assert.assertTrue(
                adminPage.isUserRoleDisplayed(),
                "User Role field is not displayed"
        );

        Assert.assertTrue(
                adminPage.isEmployeeNameDisplayed(),
                "Employee Name field is not displayed"
        );

        Assert.assertTrue(
                adminPage.isUsernameDisplayed(),
                "Username field is not displayed"
        );

        Assert.assertTrue(
                adminPage.isPasswordDisplayed(),
                "Password field is not displayed"
        );
    }
}