package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class PIMPage extends BasePage {

    private final By pimMenu =
            By.xpath("//span[text()='PIM']");

    private final By employeeListMenu =
            By.xpath("//a[text()='Employee List']");

    private final By addEmployeeMenu =
            By.xpath("//a[text()='Add Employee']");

    private final By employeeNameField =
            By.xpath("//label[text()='Employee Name']/following::input[1]");

    private final By searchButton =
            By.xpath("//button[@type='submit']");
  private final By noRecordsFound =
            By.xpath("//span[normalize-space()='No Records Found']");

    private final By recordFound =
            By.xpath("//span[contains(normalize-space(), 'Record Found')]");
    private final By orangeHRMFooterLink =
            By.xpath("//a[contains(normalize-space(), 'OrangeHRM, Inc')]");
    public void clickOrangeHRMFooterLink() {
        click(orangeHRMFooterLink);
    }
    public boolean isRecordFoundDisplayed() {
        return isDisplayed(recordFound);
    }
    public PIMPage(WebDriver driver) {

        super(driver);
    }

    @Step("Open PIM module")
    public void clickPIM() {

        click(pimMenu);
    }


    public void openEmployeeList() {

        click(employeeListMenu);
    }

    @Step("Open Add Employee page")
    public void openAddEmployee() {

        click(addEmployeeMenu);
    }

    public void searchEmployee(String employeeName) {

        type(employeeNameField, employeeName);

        By suggestion = By.xpath(
                "//div[contains(@class,'oxd-autocomplete-option')]"
                        + "//span[contains(normalize-space(),'"
                        + employeeName
                        + "')]"
        );

        try {
            click(suggestion);
        } catch (Exception e) {
            // Continue if no autocomplete suggestion appears
        }

        click(searchButton);
    }
    public boolean isEmployeeDisplayed(String firstName, String lastName) {

        By employeeLocator = By.xpath(
                "//div[contains(@class,'oxd-table-body')]"
                        + "//div[contains(@class,'oxd-table-row')]"
                        + "[.//div[contains(@class,'oxd-table-cell')"
                        + " and normalize-space()='" + firstName + "']]"
                        + "[.//div[contains(@class,'oxd-table-cell')"
                        + " and normalize-space()='" + lastName + "']]"
        );

        return isDisplayed(employeeLocator);
    }
    public boolean isEmployeeDisplayed(String fullName) {

        By employeeLocator = By.xpath(
                "//div[contains(@class,'oxd-table-body')]"
                        + "//div[contains(@class,'oxd-table-row')]"
                        + "[contains(.,'" + fullName + "')]"
        );

        return isDisplayed(employeeLocator);
    }

    public boolean isSidebarItemDisplayed(String itemName) {

        By sidebarItem = By.xpath(
                "//aside//span[normalize-space()='" + itemName + "']"
        );

        return isDisplayed(sidebarItem);
    }

    public boolean isNoRecordsFoundDisplayed() {
        return isDisplayed(noRecordsFound);
    }
}