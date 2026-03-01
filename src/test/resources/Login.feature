Feature:
   In order to do internet Banking
   As a valid Para Bank customer
   I want to login successfully
 
 Scenario Outline:  Login Successfull
 
 Given User in login page
 When User entered valid <username> and <password> credentioals
 Then User should taken to the overview page
 
 Examples:
 |username|password|
 |"autotester"|"password"|
 |"tautester"|"password"|
 
  Scenario:  Login Successfull
 
 Given User in login page
 When User entered valid credentioals
 |autotester|password|
 Then User should taken to the overview page
 
 
 
 

