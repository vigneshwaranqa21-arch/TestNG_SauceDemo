package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.Inventory_page;
import pages.Login_page;

public class Inventory_Test {

    WebDriver driver;
    Inventory_page inv;
    Login_page lo;

    @BeforeMethod
    public void browserSetUp() {

        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--disable-notifications", "--incognito");

        driver = new ChromeDriver(opt);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        inv = new Inventory_page(driver);
        lo = new Login_page(driver);
    }

    @Test
    public void headerValidation() {

        lo.navigateTo();
        lo.login("standard_user", "secret_sauce");

        Assert.assertEquals(inv.getHeaderText(),
                "Swag Labs",
                "Header validation failed");
    }

    @Test
    public void onesiePlpValidation() {

        lo.navigateTo();
        lo.login("standard_user", "secret_sauce");

        inv.openOnesie();

        Assert.assertTrue(inv.getOnesieTitle().contains("Onesie"),
                "Onesie text not present");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
