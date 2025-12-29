package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.Login_page;

public class Login_Test {

	private WebDriver driver; 
		
	private Login_page page;
		
	@BeforeMethod
	
public void browserSetUp() { // Browser Setup 1
			
	 driver = new ChromeDriver();
		
	 page = new Login_page(driver);
		 
	}
	
	
	@Test (priority =0)
	public void testValidLogin() {
	
	 page.navigateTo();
	
	 page.login("standard_user", "secret_sauce");
	 
	 String expectedUrl= "https://www.saucedemo.com/inventory.html";
	 
	 Assert.assertEquals(driver.getCurrentUrl(),expectedUrl,"Login failed: Login Successfull");
	 	 
	}	
		
	@Test (priority =2)
	
	public void invalidCred() {

		page.navigateTo();
		
		page.login("Vignesh", "geghju");
		
		String ExpectedErr= "Epic sadface: Username and password do not match any user in this service";
		 
		Assert.assertEquals(page.getErrorMessage(),ExpectedErr,"Invalid Login success");
	
	}
	

	
	@AfterMethod	
	public void tearDown() {
		
			if (driver != null) {
				driver.quit();
		
			}

	
	
	
	
	
	
	
	
	
	
	}
	
	
	
	
	
}