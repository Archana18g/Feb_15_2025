package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.ForgotPasswordPage;
import pages.LoginPage;

public class TestCase4 {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		LoginPage loginPage =new LoginPage(driver);
		loginPage.clickOnForgotPassword();
		
		ForgotPasswordPage forgotPasswordPage =new ForgotPasswordPage(driver);
		forgotPasswordPage.sendEmailOrMobNo("Test@gmail.com");
		forgotPasswordPage.verifyForgotPasswordPage();
		forgotPasswordPage.clickOnSearchBtn();
		forgotPasswordPage.verifySearchErrorMsgText();
		
	//	forgotPasswordPage.clickOnCareerLink();
	
		
		
		
}
}