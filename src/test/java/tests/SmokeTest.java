package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test
    public void openOrangeHRM() {

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("orangehrmlive.com"),
                "OrangeHRM login page was not opened"
        );
    }
}