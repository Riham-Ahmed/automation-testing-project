package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage extends BasePage {

    private final By firstNameField =
            By.name("firstName");

    private final By lastNameField =
            By.name("lastName");

    private final By saveButton =
            By.xpath("//button[@type='submit']");

    private final By firstNameRequiredMessage =
            By.xpath("//input[@name='firstName']/ancestor::div[contains(@class,'oxd-input-group')]//span");

    private final By personalDetailsHeader =
            By.xpath("//h6[text()='Personal Details']");


    public AddEmployeePage(WebDriver driver) {

        super(driver);
    }


    public void enterFirstName(String firstName) {

        type(firstNameField, firstName);
    }


    public void enterLastName(String lastName) {

        type(lastNameField, lastName);
    }


    public void clickSave() {

        click(saveButton);
    }


    public String getFirstNameRequiredMessage() {

        return getText(firstNameRequiredMessage);
    }


    public boolean isPersonalDetailsDisplayed() {

        return isDisplayed(personalDetailsHeader);
    }


    public void addEmployee(String firstName, String lastName ) {

        enterFirstName(firstName);
        enterLastName(lastName);
        clickSave();
        wait.until(driver ->
                driver.getCurrentUrl().contains("/pim/viewPersonalDetails")
        );
    }
    public boolean isFirstNameFieldDisplayed() {

        return isDisplayed(firstNameField);
    }


    public boolean isLastNameFieldDisplayed() {

        return isDisplayed(lastNameField);
    }
}
