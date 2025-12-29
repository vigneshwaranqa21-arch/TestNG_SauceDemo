package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_page{
	
		
	 private final String url = "https://www.saucedemo.com/";
	
	 // Locators
	 private By usernameField = By.id("user-name");
	 private By passwordField = By.id("password");
	 private By loginButton   = By.id("login-button");
	 private By errorMessage  = By.cssSelector("h3[data-test='error']");
	
	 private WebDriver driver;
	
	
	 public Login_page(WebDriver driver) { // Browser setup 2 
		 
		 this.driver = driver;
	 
	 }
	
	
	 public void navigateTo() {
	
		 if (!driver.getCurrentUrl().equals(url)) {
		 
			 driver.get(url);
			 
		 }}

		 // Perform login action
	
	 public void login(String username, String password) {
		
		 driver.findElement(usernameField).sendKeys(username);
	
		 driver.findElement(passwordField).sendKeys(password);
	 
		 driver.findElement(loginButton).click();
	 }
	 	 
	 public String getErrorMessage() {
		 
		 String erm = driver.findElement(errorMessage).getText();
		 
		 return erm;	
	 
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 


}






























