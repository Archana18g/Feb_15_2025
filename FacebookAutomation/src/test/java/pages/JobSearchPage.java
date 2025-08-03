package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class JobSearchPage {
	
	@FindBy (xpath = "//span[text()='Hide filters']") 
    private WebElement hideFiltersHeader ;
	
	@FindBy (xpath = "(//input[@type='radio'])[2]") 
    private WebElement radioBtnNewest ;
	
	@FindBy (xpath = "//div[text()='Messenger']") 
    private WebElement messageTechnology ;
	
	@FindBy (xpath = "//div[text()='Instagram']") 
    private WebElement instagramTechnology ;

	@FindBy (xpath = "//div[text()='WhatsApp']") 
    private WebElement WhatsupTechnology ;
	
	@FindBy (xpath = "//input[@name='Full time employment']") 
    private WebElement employmentType1 ;
	

	@FindBy (xpath = "//input[@name='Internship']") 
    private WebElement employmentType2 ;
	
	
	@FindBy (xpath = "//div[text()='London, UK']") 
    private WebElement searchLocation ;
	

	@FindBy (xpath = "//span[text()='Apply Filters']") 
    private WebElement applyFilter ;
	
	@FindBy (xpath = "//div[text()='QA Engineering Lead – WhatsApp']") 
    private WebElement givenPost ;
	
	/*
	 * @FindBy(xpath = "//div[text()='QA Engineering Lead – WhatsApp']") private
	 * WebElement ;
	 */
	
	private Wait<WebDriver> wait ; 
	
	public void verifyJobSearchPage() {
		try {
				Assert.assertTrue(hideFiltersHeader.isDisplayed());
			    System.out.println("Job Search Page Verification Successful");
        } 
		catch(Exception e) 
        {                                
	  		System.err.println("Failed to Verify JobSearch Page");
    	 }
	  }
	
     public void verifyGievnPostToSelectCategaryText() {
          try {
        	     Assert.assertTrue(givenPost.isDisplayed());
	            System.out.println("Verify The Text To Given Post  :" + givenPost.getText());
	          }
	    
	    catch(Exception e) 
	        {                                 
			   System.err.println("Failed to Verify Given Post ");
		     }
      }
      
	  public JobSearchPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
			wait = new WebDriverWait(driver,Duration.ofMillis(2000));
			}
		 
		public void clickOnRadioBtnNewest()
		{
			try {
				wait.until(ExpectedConditions.elementToBeClickable(this.radioBtnNewest));
				this.radioBtnNewest.click();
				System.out.println("Clicked on Newest Radio Button :"+ radioBtnNewest);
			}
			catch(Exception e) {
				e.printStackTrace(); 
				   System.err.println("Failed to Clicked on Newest Radio Button:");
		           }
		}
		
	public void clickOnMessageTechnology()
		{
		try {
				wait.until(ExpectedConditions.elementToBeClickable(this.messageTechnology));
			    this.messageTechnology.click();	
			    System.out.println("Clicked on Message as a Technology :"+ messageTechnology);
		}
		catch(Exception e) {
			e.printStackTrace(); 
			   System.err.println("Failed to Clicked on Message as a Technology");
	           }
			    
		}
		
		
	public void clickOnInstaTechnology()
		{
		  try {
				wait.until(ExpectedConditions.elementToBeClickable(this.instagramTechnology));
				this.instagramTechnology.click();
				 System.out.println("Clicked on Instagram as a Technology :"+ instagramTechnology);
			}
			catch(Exception e) {
				e.printStackTrace(); 
				   System.err.println("Failed to Clicked on Instagram as a Technology");
		           }
				    
		}
		
	public void clickOnWhatsupTechnology()
		{
		    try {
				wait.until(ExpectedConditions.elementToBeClickable(this.WhatsupTechnology));
				this.WhatsupTechnology.click();
				 System.out.println("Clicked on  Whatsup as a Technology :"+ WhatsupTechnology);
			}
			catch(Exception e) {
				e.printStackTrace(); 
				   System.err.println("Failed to Clicked on Whatsup as a Technology");
		           }
		}
		
	public void clickOnFullTimeEmployment()
		{
		    try {
				wait.until(ExpectedConditions.elementToBeClickable(this.employmentType1));
				this.employmentType1.click();
				 System.out.println("Clicked on Full Time Employment :"+ employmentType1);
			}
			catch(Exception e) {
				e.printStackTrace(); 
				   System.err.println("Failed to Clicked on Full Time Employment");
		           }
				
				
		}
		
		public void clickOnInternship()
			{
			 try {
					wait.until(ExpectedConditions.elementToBeClickable(this.employmentType2));
				    this.employmentType2.click();
				    System.out.println("Clicked on Internship :"+ employmentType2);
				}
			catch(Exception e) {
					e.printStackTrace(); 
					   System.err.println("Failed to Clicked on Internship");
			        }
					 
			    
			    
			}
		
	public void clicOnLocationLondonUK()
	     {
		   try {
				wait.until(ExpectedConditions.visibilityOf(this.searchLocation));
			    this.searchLocation.click();
			    System.out.println("Clicked on Location successfully :"+ searchLocation);
			}
		catch(Exception e) {
				e.printStackTrace(); 
				   System.err.println("Failed to Clicked on Location");
		        }
			    
			    
			}
		
		public void clicOnApplyFilter()
		{
			try {
			wait.until(ExpectedConditions.visibilityOf(this.applyFilter));
		    this.applyFilter.click();
		    System.out.println("Clicked on Apply Filter :"+ applyFilter);
			}
		catch(Exception e) {
				e.printStackTrace(); 
				   System.err.println("Failed to Clicked on Apply Filter");
		        }
			    
		   }
		
		public void JobSearch(String searchLocation) {
			this.clickOnRadioBtnNewest();
			this.clickOnMessageTechnology();
			this.clickOnInstaTechnology();
			this.clickOnWhatsupTechnology();
			this.clickOnFullTimeEmployment();
			this. clickOnInternship();
			this.clicOnLocationLondonUK();
			
		}
		    
		

		
		
		public void printJobsInLondonUKAndWhatsApp() {
			try {
				wait.until(ExpectedConditions.visibilityOf(this.givenPost));
			   
			    System.out.println("Jobs in London, UK and related to WhatsApp :"+ givenPost.getText());
				}
			catch(Exception e) {
					e.printStackTrace(); 
					   System.err.println("Failed to show the Post ");
			        }
				    
			   }
		
}

		
		
		
		
		
		
				
		 
		
	     
	
		
	
	
	
		        
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


