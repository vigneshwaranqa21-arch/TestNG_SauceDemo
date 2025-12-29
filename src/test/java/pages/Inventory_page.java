package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Inventory_page {

    private WebDriver driver;

    public Inventory_page(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By swagLabHeader = By.xpath("//*[@class='header_label']/child::div[text()='Swag Labs']");
    By menuBtn = By.id("react-burger-menu-btn");
    By aboutLink = By.id("about_sidebar_link");
    By onesieItem = By.id("item_2_title_link");
    By onesieTitle = By.xpath("//*[contains(text(),'Sauce Labs Onesie')]");
    By addToCartBtn = By.id("add-to-cart");

    
    public String getHeaderText() {
        return driver.findElement(swagLabHeader).getText();
    }

    public void openMenu() {
        driver.findElement(menuBtn).click();
    }

    public void clickAbout() {
        driver.findElement(aboutLink).click();
    }

    public void openOnesie() {
        driver.findElement(onesieItem).click();
    }

    public String getOnesieTitle() {
        return driver.findElement(onesieTitle).getText();
    }

    public void addToCart() {
        driver.findElement(addToCartBtn).click();
    }
}
