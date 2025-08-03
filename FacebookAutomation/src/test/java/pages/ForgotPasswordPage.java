package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ForgotPasswordPage {
	
	@FindBy (css=(".uiHeaderTitle"))
    private WebElement headerTital;
	
	@FindBy (id=("identify_email"))
    private WebElement emailOrMobNo;
	  
    @FindBy (css=("#did_submit"))
    private WebElement searchBtn;
    
    @FindBy (xpath=("//div[text()='No search results']"))
    private WebElement searchErrorMsg;
    
	  
		  
	 private Wait<WebDriver> wait ;
	 
	 public void verifyForgotPasswordPage() {
		 try {
			    Assert.assertTrue(headerTital.isDisplayed());
			    System.out.println("Verify Forgot Password Page Successful");
	        } 
		catch(Exception e) 
		        {                                
			  		System.err.println("Failed to Verify Forgot Password Page");
		    	 }
		  }
	 
	 public void verifySearchErrorMsgText() {
		 try {
			 wait.until(ExpectedConditions.visibilityOf(this.searchErrorMsg));
			 Assert.assertTrue(searchErrorMsg.isDisplayed());
	            System.out.println("Verify Search Error Message Successfully :" + searchErrorMsg.getText());
	          }
	    
	    catch(Exception e) 
		        {                                 
				   System.err.println(" Failed To Verify Search Error Message");
			     }
   
	 }
	 	
	public ForgotPasswordPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
			wait = new WebDriverWait(driver,Duration.ofMillis(2000));
			}
	
	public void sendEmailOrMobNo(String emailOrMobNo)
	{
		try {
				wait.until(ExpectedConditions.visibilityOf(this.emailOrMobNo));
				this.emailOrMobNo.sendKeys(emailOrMobNo);
				System.out.println("Send data to Email Or Mobile Number field :"+ emailOrMobNo);
			}
     
       catch(Exception e) {                           //common handling for all exception
			   e.printStackTrace(); 
			   System.err.println("Failed to send data to Email Or Mobile Number field");
		       }
			
			
	}
	
	public void clickOnSearchBtn()
		{
		   try {
				wait.until(ExpectedConditions.elementToBeClickable(this.searchBtn));
			    this.searchBtn.click();	
			    System.out.println("Clicked On Search Button :"+ searchBtn);
			}
    
      catch(Exception e) {                           
			   e.printStackTrace(); 
			   System.err.println("Failed to Clicked On Search Button");
		       }
		}
	
		
	public void ForgotPassword(String emailOrMobNo) {
			this.sendEmailOrMobNo(emailOrMobNo);
			this.clickOnSearchBtn();
			
		  
	}
}







