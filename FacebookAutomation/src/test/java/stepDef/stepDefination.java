package stepDef;

import org.openqa.selenium.WebDriver;


import core.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CareerPage;
import pages.ForgotPasswordPage;
import pages.JobSearchPage;
import pages.LoginPage;
import pages.SignUpPage;

public class stepDefination extends DriverFactory {
	private LoginPage loginPage;
	private ForgotPasswordPage forgotPasswordPage ;
	private SignUpPage 	signUpPage ;
	private CareerPage careerPage ;
	private JobSearchPage jobSearchPage ;
	
	
	//Scenario 1- Verify login with valid credentials
	 @Given("User is on the login page")
	 public void user_is_On_the_Facebook_login_Page() {
		 
       loginPage = new LoginPage(driver);
       loginPage.verifyLoginPage();
 }

   @When("User enters valid username {string} and password {string}")
   public void user_enters_valid_username_and_password(String username,String password ) {
	        loginPage = new LoginPage(driver);
		    loginPage.sendUserName(username);
		    loginPage.sendPasswordName(password);
 }
   
      @Then("User clicks on the Login button")
	   public void user_click_on_login_button() {
		   loginPage = new LoginPage(driver);
		    loginPage.clickOnLoginButton();
}
    
    @Then("User should be redirected to the home page")
       public void user_rediret_to_Home_Page() {
    	loginPage = new LoginPage(driver);
    	loginPage.verifyUserOnHomePage();
  }
    
   // Scenario 2 - Verify login with invalid credentials
    @When("User enters invalid username {string} and password {string}")
    public void user_enters_Invalid_username_and_password(String username, String password) {
    	loginPage = new LoginPage(driver);
 		    loginPage.sendUserName(username);
 		    loginPage.sendPasswordName(password);
  }
    
    @Then("An error message should be displayed saying {string}")
    public void error_message_should_be_displayed(String expectedMessage) {
    	loginPage = new LoginPage(driver);
    	loginPage.verifyInvalidUsernameOrPasswordText();
    	
  } 
    //Scenario 3- Verify forgot password with invalid email or phone number
    @Given("User clicks on the Forgotten password? link")
        public void user_click_on_Forgot_Pasword() {
    	
        loginPage = new LoginPage(driver);
        loginPage.clickOnForgotPassword();
    }      
        
    @When("User enters invalid email or phone number {string}") 
      public void user_enter_invalid_email_or_mobileNumber(String emailOrMobileNumber){
    	
       forgotPasswordPage =new ForgotPasswordPage(driver);
       forgotPasswordPage.sendEmailOrMobNo(emailOrMobileNumber);
       forgotPasswordPage.verifyForgotPasswordPage();
  } 
    
	 @When("User clicks on the Search button")
	 public void user_click_on_search_button() {
		 forgotPasswordPage =new ForgotPasswordPage(driver);
		 forgotPasswordPage.clickOnSearchBtn();
	 }
		 
@Then("A search error message should be displayed saying Account disabled")
public void a_search_error_message_should_be_displayed_saying_account_disabled() throws InterruptedException {
		 
		Thread.sleep(2000);
		 forgotPasswordPage =new ForgotPasswordPage(driver);
		forgotPasswordPage.verifySearchErrorMsgText();
		
	}
	//Scenario 4- Verify Create new account
	@Given("User clicks on the Create new account button")
	public void click_on_create_new_account() {
		
		loginPage = new LoginPage(driver);
        loginPage.clickCreateNewAc();
 }
		
	@Given("User is on the SignUp page")
	public void user_on_SignUp_Page() {
			
		 signUpPage = new SignUpPage(driver);
	     signUpPage.verifySignUpPage();
	}
	
	@When("User enters valid first name {string} and last name {string}")
	 public  void user_enter_firstName_and_lastName(String fisrtName,String LastName) {
		
		signUpPage = new SignUpPage(driver);
		signUpPage.sendFirstName(fisrtName);
		signUpPage.sendLastName(LastName);
	}
	
	@When("User selects Birth Date {string}, {string}, {string}")
	 public void selectBirthDate(String day, String month, String year) {
		
		signUpPage = new SignUpPage(driver);
		signUpPage.selectDay();
		signUpPage.selectMonth();
		signUpPage.selectYear();
	}
	
	@When("User selects gender {string}")
	public void user_select_gender(String female) {
		
		signUpPage = new SignUpPage(driver);
		signUpPage.clickOnFemaleRadioBtn();
	}
	
	@When("User enters mobile number or email {string}")
	public void enter_mobileNumber_or_email(String MobileNumberOrEmail) {
		signUpPage = new SignUpPage(driver);
		signUpPage.sendMobileNumberOrEmailAddrs(MobileNumberOrEmail);
	}
	
	@When("User enters new password {string}")
	public void enter_new_password(String newPassword) {
		signUpPage = new SignUpPage(driver);
		signUpPage.sendNewPassword(newPassword);
	}
	

	@When("User clicks on Sign Up button")
	public void user_click_on_SignUp_button() throws InterruptedException {
		Thread.sleep(2000);
		signUpPage = new SignUpPage(driver);
		signUpPage.clickOnsignUpBtn();
	}
	
	//Scenario 5- Verify Submit empty sign up form
	@When("User clicks on Sign button without entering any details")
	public void user_clicks_on_sign_button_without_entering_any_details() {
		signUpPage = new SignUpPage(driver);
		signUpPage.clickOnsignUpBtn();
		
	}
	
	@Then("Appropriate error messages should be displayed for all mandatory fields") 
	public void  error_message_should_display() {
		signUpPage = new SignUpPage(driver);
		signUpPage.verifySignUpBtnWithoutEnteringAnyDataText();
		
	}
	
	//Scenario 6 - Verify Facebook Career Page in Job Search Filters

     @When("User clicks on the Careers link in the footer")
    public void user_clicks_on_careers_link_in_footer() {
    	 
    	loginPage = new LoginPage(driver);
    	loginPage.clickOnCareerLink();
   }

    @When("User click on Job search link in footer.")
    public void user_clicks_on_job_search_link() {
    	careerPage = new CareerPage(driver);
    	careerPage.clickOnJobSearchLink();
   }

    @Then("User navigate to the Job Search home page")
    public void user_navigate_to_job_search_home() {
         jobSearchPage = new JobSearchPage(driver);
         jobSearchPage.verifyJobSearchPage();
    }

    @When("User selects Newest in the Sort By option")
    public void user_selects_newest_sort_by() {
    	jobSearchPage = new JobSearchPage(driver);
        jobSearchPage.clickOnRadioBtnNewest();
    }

    @When("User select the Whatsup  as a Technologies .")
    public void user_selects_whatsapp_technology() {
    	jobSearchPage = new JobSearchPage(driver);
        jobSearchPage.clickOnWhatsupTechnology();
    }

    @When("User select the Full time Employment  under Employment Type.")
    public void user_selects_full_time_employment_type() {
    	jobSearchPage = new JobSearchPage(driver);
        jobSearchPage.clickOnFullTimeEmployment();
    }

    @When("User selects London as the job location")
    public void user_selects_london_location() {
    	jobSearchPage = new JobSearchPage(driver);
        jobSearchPage.clicOnLocationLondonUK();
    }

    @When("User click on Apply Filter button.")
    public void user_clicks_apply_filter_button() {
    	jobSearchPage = new JobSearchPage(driver);
        jobSearchPage.clicOnApplyFilter();
    }

    @Then("The list of jobs available with  WhatsApp team in London sorted by Newest and filtered as Full Time")
    public void verify_filtered_job_list() {
    	jobSearchPage = new JobSearchPage(driver);
    	jobSearchPage.verifyGievnPostToSelectCategaryText();
    }
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

		 
		 
		 
		 
		 
		 
		 
		 
		 
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

