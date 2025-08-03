
Feature: Verify Facebook Login Page

Scenario: Verify login with valid credentials
  Given User is on the login page
  When User enters valid username 'test@gmail.com' and password 'asdf123'
  And User clicks on the Login button
  Then User should be redirected to the home page

Scenario: Verify login with invalid credentials
  Given User is on the login page
  When User enters invalid username 'asdfg' and password '1111111'
    And User clicks on the Login button
  Then An error message should be displayed saying "Invalid username or password"

Scenario: Verify forgot password with invalid email or phone number
  Given User is on the login page
  When User clicks on the Forgotten password? link
  And User enters invalid email or phone number 'abcd@gmail.com'
  And User clicks on the Search button
  Then A search error message should be displayed saying Account disabled

Scenario: Verify Create new account
  Given User is on the login page
  When User clicks on the Create new account button
  And User is on the SignUp page
  And User enters valid first name 'Tina' and last name 'Sen' 
  And User selects Birth Date '10', 'May', '1995'
  And User selects gender 'Female'
  And User enters mobile number or email 'tina@gmail.com'
  And User enters new password 'Test123'
  Then User clicks on Sign Up button
  
Scenario: Verify Submit empty sign up form
  Given User is on the SignUp page
  When User clicks on Sign button without entering any details
  Then Appropriate error messages should be displayed for all mandatory fields
  
Scenario: Verify Facebook Career Page in Job Search Filters
 Given User is on the login page
When User clicks on the Careers link in the footer
And User click on Job search link in footer.
Then User navigate to the Job Search home page
When User selects Newest in the Sort By option
And  User select the Whatsup  as a Technologies .
And  User select the Full time Employment  under Employment Type.
And User selects London as the job location
And  User click on Apply Filter button.
Then The list of jobs available with  WhatsApp team in London sorted by Newest and filtered as Full Time
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  