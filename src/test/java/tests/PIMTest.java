package tests;

import base.BaseTest;
import pages.AddEmployeePage;
import pages.LoginPage;
import pages.PIMPage;
import utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Set;

public class PIMTest extends BaseTest {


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


    // TC4

    @Test
    public void searchExistingEmployee() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        String firstName =
                JsonDataReader.getValue(
                        "existingEmployee",
                        "firstName"
                );

        pimPage.clickPIM();
        pimPage.openEmployeeList();

        pimPage.searchEmployee(firstName);

        Assert.assertTrue(
                pimPage.isRecordFoundDisplayed(),
                "Searched employee was not found"
        );
    }
    // TC5
    @Test
    public void searchNonExistingEmployee() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        String invalidEmployee =
                JsonDataReader.getValue(
                        "invalidEmployee",
                        "name"
                );

        pimPage.clickPIM();
        pimPage.openEmployeeList();

        pimPage.searchEmployee(invalidEmployee);

        Assert.assertTrue(
                pimPage.isNoRecordsFoundDisplayed(),
                "No Records Found message was not displayed"
        );
    }


    // TC6
    @Test
    public void openAddEmployeePage() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        pimPage.clickPIM();
        pimPage.openAddEmployee();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/pim/addEmployee"),
                "Add Employee page URL is incorrect"
        );

        AddEmployeePage addEmployeePage =
                new AddEmployeePage(driver);

        Assert.assertTrue(
                addEmployeePage.isFirstNameFieldDisplayed(),
                "First Name field is not displayed"
        );

        Assert.assertTrue(
                addEmployeePage.isLastNameFieldDisplayed(),
                "Last Name field is not displayed"
        );
    }


    // TC7
    @Test
    public void addEmployeeWithEmptyFirstName() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        pimPage.clickPIM();
        pimPage.openAddEmployee();

        AddEmployeePage addEmployeePage =
                new AddEmployeePage(driver);

        String lastName =
                JsonDataReader.getValue(
                        "employee",
                        "lastName"
                );

        addEmployeePage.enterLastName(lastName);

        addEmployeePage.clickSave();

        Assert.assertEquals(
                addEmployeePage.getFirstNameRequiredMessage(),
                "Required",
                "Required validation was not displayed under First Name"
        );
    }


    // TC8

    @Test

    public void addEmployeeSuccessfully() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        pimPage.clickPIM();

        pimPage.openAddEmployee();

        AddEmployeePage addEmployeePage =

                new AddEmployeePage(driver);

        String firstName =

                JsonDataReader.getValue(

                        "employee",

                        "firstName"

                );

        String lastName =

                JsonDataReader.getValue(

                        "employee",

                        "lastName"

                );

        addEmployeePage.addEmployee(

                firstName,

                lastName

        );

        Assert.assertTrue(

                addEmployeePage.isPersonalDetailsDisplayed(),

                "Personal Details page was not opened"

        );

        pimPage.clickPIM();

        pimPage.openEmployeeList();

        pimPage.searchEmployee(firstName);

        Assert.assertTrue(
                pimPage.isRecordFoundDisplayed(),
               "New employee was not found in Employee List"

        );

    }
    //tc10
    @Test
    public void footerOrangeHRMLinkOpensNewTab() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        pimPage.clickPIM();

        String originalWindow = driver.getWindowHandle();

        Set<String> originalWindows = driver.getWindowHandles();

        pimPage.clickOrangeHRMFooterLink();

        Set<String> allWindows = driver.getWindowHandles();

        String newWindow = null;

        for (String window : allWindows) {

            if (!window.equals(originalWindow)) {

                newWindow = window;
                break;
            }
        }

        Assert.assertNotNull(
                newWindow,
                "OrangeHRM link did not open a new tab"
        );

        driver.switchTo().window(newWindow);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("orangehrm.com"),
                "OrangeHRM URL was not opened. Actual URL: "
                        + driver.getCurrentUrl()
        );

        driver.close();

        driver.switchTo().window(originalWindow);
    }
    //TC11
    @Test
    public void verifySidebarMenuItems() {

        login();

        PIMPage pimPage = new PIMPage(driver);

        String[] expectedMenuItems = {
                "Admin",
                "PIM",
                "Leave",
                "Time",
                "Recruitment",
                "My Info",
                "Performance",
                "Dashboard",
                "Directory"
        };

        for (String menuItem : expectedMenuItems) {

            Assert.assertTrue(
                    pimPage.isSidebarItemDisplayed(menuItem),
                    menuItem + " is not displayed in Sidebar"
            );
        }
    }
}