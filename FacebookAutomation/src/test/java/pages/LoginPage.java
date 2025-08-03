package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
	
	@FindBy (xpath = "//h2[contains(text(),'Facebook helps you')]") 
    private WebElement header ;
	
	@FindBy (xpath = "//input[@id='email']") 
    private WebElement userName ;
	
	@FindBy (xpath = "//input[@id='pass']") 
    private WebElement password ;
	
	@FindBy (xpath = "//button[@name='login']") 
    private WebElement loginBtn ;
	
	@FindBy (xpath = "//span[text()='Create story']") 
    private WebElement isCreateStoryVisisble ;

	@FindBy (xpath = "//a[text()='Forgotten password?']") 
    private WebElement forgotPass ;

	@FindBy (xpath = "//a[text()='Create new account']") 
    private WebElement createNewAc ;
	
	 @FindBy (xpath = "(//div[@id='pageFooterChildren']//a )[20]") 
	 private WebElement careerLink ;


	@FindBy (xpath = "//div[text()='Wrong credentials']")    //._9ay7
    private WebElement invalidUserNameOrPasswordErrorMessage ;
	
	private Wait<WebDriver> wait ;
	
	 
	public void verifyLoginPage() {
	   try {
		     Assert.assertTrue(header.isDisplayed());
			    System.out.println(" Login page verification successful:"+ header.getText() );
	        } 
	   
	  catch(Exception e)        //common handling for all exception
	         {                                 
		  		System.err.println("Failed to Verify Login Page ");
	     	 }
	}  
	
	  public void verifyInvalidUsernameOrPasswordText() {
		    try {
		    	 Assert.assertTrue(invalidUserNameOrPasswordErrorMessage.isDisplayed());
		            System.out.println("Verify Error Message Successfully :" + invalidUserNameOrPasswordErrorMessage.getText());
		        }
		    
		    catch(Exception e) 
		        {                                 
				   System.err.println("Failed to verify error Message ");
			     }
	}  
		
	  public void verifyUserOnHomePage() {
		  
		  try {
			     Assert.assertTrue(isCreateStoryVisisble.isDisplayed());
				    System.out.println(" Home page verification successful:"+ isCreateStoryVisisble.getText() );
		        } 
		   
		  catch(Exception e)        //common handling for all exception
		         {                                 
			  		System.err.println("Failed to Verify Home Page ");
		     	 }
		}  
		  
	  
	  
	  
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofMillis(2000));
		}
	 
	public void sendUserName(String userName) { 
			try	{
					wait.until(ExpectedConditions.visibilityOf(this.userName));
					this.userName.sendKeys(userName);
					System.out.println("Send data to UserName field :"+ userName);
				}
		     
		    catch(Exception e) {    //common handling for all exception
			   e.printStackTrace(); 
			   System.err.println("Failed to send data to UserName field");
	           }
      }  
	
	public void sendPasswordName(String password) {
		try {
				wait.until(ExpectedConditions.visibilityOf(this.password));
			   this.password.sendKeys(password);
			   System.out.println("Send data to Password field :"+ password); 
			}
		catch(Exception e) {    //common handling for all exception
			   e.printStackTrace(); 
			   System.err.println("Failed to send data to Password field:");
	           }
     }   
		
		
	public void clickOnLoginButton()
		{
		 try {
				wait.until(ExpectedConditions.elementToBeClickable(this.loginBtn));
				loginBtn.click();
				 System.out.println("Clicked on Login Button :"+ loginBtn); 
		     }
		 catch(Exception e) {                      //common handling for all exception
			   e.printStackTrace(); 
			   System.err.println("Failed to Clicked on Login Button "); 
	          }
		}

	public void clickOnForgotPassword()
		{
		  try {
				wait.until(ExpectedConditions.elementToBeClickable(this.forgotPass));
				forgotPass.click();
				System.out.println("Clicked on Forgot password :"+ forgotPass); 
		      }
		  catch(Exception e) {    
			   e.printStackTrace(); 
			   System.err.println("Failed to Clicked on Forgot password ");
	           }
		}
	
	public void clickCreateNewAc()
		{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.createNewAc));
			createNewAc.click();
			System.out.println("Clicked on Create New Account :"+ createNewAc); 
		   }
	    catch(Exception e) {    
			   e.printStackTrace();
			   System.err.println("Failed to Clicked on Create New Account"); 
	        }
		}
	
	public void clickOnCareerLink()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.careerLink));
		    this.careerLink.click();
		    System.out.println("Clicked on Career Link :"+ careerLink); 
	       }
		catch(Exception e) {
			 System.err.println("Failed to Clicked on Career Link"); 
			   e.printStackTrace(); 
			   
	        }
	}
	
	
	
	
	
	
	public void login(String userName,String password) {         
		this.sendUserName(userName);
		this.sendPasswordName(password);
		this.clickOnLoginButton();
		this.clickCreateNewAc();
		this.clickOnForgotPassword();
		this.clickOnCareerLink();
	}
	
}

	
	
	
	
	
	
	


