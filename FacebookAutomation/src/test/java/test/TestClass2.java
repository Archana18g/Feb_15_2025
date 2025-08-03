package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import pages.LoginPage;
import pages.SignUpPage;

public class TestClass2 {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		LoginPage loginPage =new LoginPage(driver);
		loginPage.clickCreateNewAc();
		
		SignUpPage signUpPage = new SignUpPage(driver);
		
		
		signUpPage.sendFirstName("Tina");
		signUpPage.sendLastName("Patil");
		signUpPage.clickOnFemaleRadioBtn();
		//signUpPage.clickOnMaleRadioBtn();
		signUpPage.selectDay();
		signUpPage.selectMonth();
		signUpPage.selectYear();
		signUpPage.clickOnFemaleRadioBtn();
		signUpPage.sendMobileNumberOrEmailAddrs("4567899023");
		signUpPage.sendNewPassword("1111111");
		signUpPage.verifySignUpPage();
		
		
		
		
		
		signUpPage.clickOnsignUpBtn();
		
		
	

}
}