package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CareerPage {
	
	
	
	@FindBy (xpath = "//a[text()='Job search']") 
    private WebElement jobSearchLink ;
	
	
	
	
    private Wait<WebDriver> wait ;
    
        
	
	public CareerPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofMillis(2000));
		}
	
	
	 
	public void clickOnJobSearchLink()
		{
		  try {
				wait.until(ExpectedConditions.elementToBeClickable(this.jobSearchLink));
				this.jobSearchLink.click();
				System.out.println("Clicked on Job Search Link successfully:" + jobSearchLink );
		  }
		  catch(Exception e) {
			  e.printStackTrace();
			  System.err.println("Failed to Clicked On Job search Link");
		  }
		}
	
	
}
	


