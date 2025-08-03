package test;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.CareerPage;

import pages.ForgotPasswordPage;
import pages.JobSearchPage;
import pages.LoginPage;

public class TestClass3 {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		

		LoginPage loginPage =new LoginPage(driver);
		loginPage.clickOnCareerLink();
		
		CareerPage careerPage = new CareerPage(driver);
		
		JavascriptExecutor js = (JavascriptExecutor)driver ;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000); 
		
         careerPage.clickOnJobSearchLink();
        
		
		JobSearchPage jobSearchPage = new JobSearchPage(driver);
		Thread.sleep(3000);
		
		jobSearchPage.verifyJobSearchPage();
		jobSearchPage.clickOnRadioBtnNewest();
	//	jobSearchPage.clickOnMessageTechnology();
		jobSearchPage.clickOnWhatsupTechnology();
		jobSearchPage.clickOnFullTimeEmployment();
	//	jobSearchPage.clickOnInternship();
		js.executeScript("window.scrollBy(0,300)");
		jobSearchPage.clicOnLocationLondonUK();
		jobSearchPage.clicOnLocationLondonUK();
		jobSearchPage.clicOnApplyFilter();
	
		
		jobSearchPage.printJobsInLondonUKAndWhatsApp();
	
	}

}
