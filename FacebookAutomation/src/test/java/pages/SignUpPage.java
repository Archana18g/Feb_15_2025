package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SignUpPage {
	
	
	@FindBy (xpath = "//a[text()='Already have an account?']") 
    private WebElement pageVerifyText ;

	@FindBy (xpath = "//input[@name='firstname']") 
    private WebElement firstName ;
	
	@FindBy (xpath = "//input[@name='lastname']") 
    private WebElement lastName ;
	
	@FindBy (xpath = "//select[@id='day']") 
    private WebElement dayDropDown ;

	@FindBy (xpath = "//select[@id='month']") 
    private WebElement monthDropDown ;
	
	@FindBy (xpath = "//select[@id='year']") 
    private WebElement yearDropDown ;
	
	@FindBy (xpath = "(//input[@type='radio'])[1]") 
    private WebElement femaleRadioBtn ;
	
	@FindBy (xpath = "(//input[@type='radio'])[2]") 
    private WebElement maleRadioBtn ;

	@FindBy (xpath = "(//input[@type='radio'])[3]") 
    private WebElement customRadioBtn ;
	
	@FindBy (name = "reg_email__") 
    private WebElement mobileNumberOrEmailAddrs ;

	@FindBy ( name = "reg_passwd__") 
    private WebElement newPassword ;
	
	@FindBy (xpath = "(//button[text()='Sign Up'])[1]") 
    private WebElement signUpBtn ;    
	   
	@FindBy (xpath = "//div[@class='uiContextualLayer uiContextualLayerLeft']") 
    private WebElement  verifyErrorText ;
	
	private Wait<WebDriver> wait ;
	
	public void verifySignUpPage() {
		try { 
			    Assert.assertTrue(pageVerifyText.isDisplayed());
			    System.out.println("SignUp page verification successful");
            } 
		
	   catch(Exception e) 
	         {                                
		  		System.err.println("Failed to Verify SignUp Page ");
	     	 }

		}	
	
	public void verifySignUpBtnWithoutEnteringAnyDataText() {
		try { 
			    Assert.assertTrue(verifyErrorText.isDisplayed());
			    System.out.println("Verify The Error Message : "+verifyErrorText.getText());
            } 
		
	   catch(Exception e) 
	         {                                
		  		System.err.println("Failed to Verify Error Message ");
	     	 }

		}	
	
	
	
		
	
	 public SignUpPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofMillis(2000));  
		}
	 
	public void sendFirstName(String firstName)
	{
		  try {
				wait.until(ExpectedConditions.visibilityOf(this.firstName));
				this.firstName.sendKeys(firstName);
				System.out.println("Send data to FirstName field :"+ firstName);
			}
		  catch(Exception e) {    
			   e.printStackTrace(); 
			   System.err.println("Failed to send data to FirstName field");
	         }
	}	  
	
	public void sendLastName(String lastName)
	{
		  try {	
			wait.until(ExpectedConditions.visibilityOf(this.lastName));
		    this.lastName.sendKeys(lastName);
		    System.out.println("Send data to LastName field :"+ lastName);
	       }
		  catch(Exception e) {    
				   e.printStackTrace(); 
				   System.err.println("Failed to send data to LastName field");
		         }
	}
	
	public void selectDay() {
		try {
		Select select = new Select(this.dayDropDown);
		select.selectByIndex(17);
		System.out.println("Day selected successfully:"+ dayDropDown);
		}
		catch(Exception e) {    
			   e.printStackTrace(); 
			   System.err.println("Failed to select Day ");
	         }
	}
	 
	public void selectMonth() {
		try {
				Select select = new Select(this.monthDropDown);
				select.selectByValue("3");
				System.out.println("Month selected successfully:"+ monthDropDown);
		}
		catch(Exception e) {    
			   e.printStackTrace(); 
			   System.err.println("Failed to select Month");
	         }
	}
	
	public void selectYear() {
		try {
				Select select = new Select(this.yearDropDown);
				select.selectByVisibleText("2000");
				System.out.println("Year selected successfully:"+ yearDropDown);
		   }
		catch(Exception e) {    
			   e.printStackTrace(); 
			   System.err.println("Failed to select Year");
	         }
	}
	
	public void clickOnFemaleRadioBtn()
	{
		try {
				wait.until(ExpectedConditions.elementToBeClickable(this.femaleRadioBtn));
				this.femaleRadioBtn.click();
				System.out.println("Clicked on Female radio button:"+ femaleRadioBtn);
		  }
		catch(Exception e) {    
		      e.printStackTrace(); 
			  System.err.println("Failed to clicked on Female radio button");
			 }	
				
	}
	public void clickOnMaleRadioBtn()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.maleRadioBtn));
			this.maleRadioBtn.click();
			System.out.println("Clicked on Male radio button :"+ maleRadioBtn);
		  }
		catch(Exception e) {    
		      e.printStackTrace(); 
			  System.err.println("Failed to Clicked on Male radio button");
			 }	
					
			
	}
	public void clickOnCustomRadioBtn()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.customRadioBtn));
			this.customRadioBtn.click();
			System.out.println("Clicked on  Custom radio button :"+ customRadioBtn);
		}
	  catch(Exception e) {    
		   e.printStackTrace(); 
		   System.err.println("Failed to Clicked on Custom radio button");
         }

	}

	public void sendMobileNumberOrEmailAddrs(String mobileNumberOrEmailAddrs)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.mobileNumberOrEmailAddrs));
			this.mobileNumberOrEmailAddrs.sendKeys(mobileNumberOrEmailAddrs);
			System.out.println("Send data to Mobile Number Or Email Address field:"+ mobileNumberOrEmailAddrs);
		}
	  catch(Exception e) {    
		   e.printStackTrace(); 
		   System.err.println("Failed to Send data to Mobile Number Or Email Address field");
         }

			
	}
	
	public void sendNewPassword(String newPassword)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.newPassword));
			this.newPassword.sendKeys(newPassword);
			System.out.println("Send data to New Password Field:"+ newPassword);
		}
	  catch(Exception e) {    
		   e.printStackTrace(); 
		   System.err.println("Failed to Send data to New Password Field");
         }
			
	}
	
	public void clickOnsignUpBtn()
	{
		try {
		wait.until(ExpectedConditions.elementToBeClickable(this.signUpBtn));
	    this.signUpBtn.click();	
	    System.out.println("Clicked on SignUp Button:" + signUpBtn);
		}
	    catch(Exception e) {
	    	e.printStackTrace();
	    	System.err.println("Failed to Clicked On SignUp Button");
	     }
	}
	

	
	public void SignUpPage(String firstName,String lastName,String mobileNumberOrEmailAddrs,String newPassword) {
		this.sendFirstName(firstName);
		this.sendLastName(lastName);
		this.selectDay();
		this.selectMonth();
		this.selectYear();
		this.clickOnFemaleRadioBtn();
		this.clickOnMaleRadioBtn();
		this.clickOnCustomRadioBtn();
		this.sendMobileNumberOrEmailAddrs(mobileNumberOrEmailAddrs);
		this.sendNewPassword(newPassword);
		this.clickOnsignUpBtn();
		
	    }
	
	
	
	
	
	
	
	
}	
	
	
	
	
	
	


