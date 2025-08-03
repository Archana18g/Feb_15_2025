package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginPage;

public class TestClass1 {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		LoginPage loginPage =new LoginPage(driver);
		
		loginPage.sendUserName("gayakwadarchu18@gmail.com");
		loginPage.sendPasswordName("********");
		loginPage.verifyLoginPage();
		loginPage.clickOnLoginButton();
		loginPage.verifyUserOnHomePage();

		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
