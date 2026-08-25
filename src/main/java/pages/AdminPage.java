package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    private final By adminMenu =
            By.xpath("//span[normalize-space()='Admin']");

    private final By addButton =
            By.xpath("//button[normalize-space()='Add']");

    private final By userRoleLabel =
            By.xpath("//label[normalize-space()='User Role']");

    private final By employeeNameLabel =
            By.xpath("//label[normalize-space()='Employee Name']");

    private final By usernameLabel =
            By.xpath("//label[normalize-space()='Username']");

    private final By passwordLabel =
            By.xpath("//label[normalize-space()='Password']");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void clickAdmin() {
        click(adminMenu);
    }

    public void clickAdd() {
        click(addButton);
    }

    public boolean isUserRoleDisplayed() {
        return isDisplayed(userRoleLabel);
    }

    public boolean isEmployeeNameDisplayed() {
        return isDisplayed(employeeNameLabel);
    }

    public boolean isUsernameDisplayed() {
        return isDisplayed(usernameLabel);
    }

    public boolean isPasswordDisplayed() {
        return isDisplayed(passwordLabel);
    }
}