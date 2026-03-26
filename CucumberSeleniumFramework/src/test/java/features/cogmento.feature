 @RegressionSuite
Feature: Test cogmento CRM Application

Background: 

	Given user should be on login page
	And user enter username and password
	And user click on login button

@Regression
Scenario: Test create new Contact Page functionality
    Given user click on contact link
    And user click on create button
    When user enter first name and last name
    And user enter email and description
    And user click on save button
    Then verify created contact 
    
    
@Smoke @Skip
Scenario: Test create new deals in deals page
     Given user click on deals link
     And user click on create button in deals page
     When user enter deals name and description
     And user click on save button in deals page
     Then user verify creadted new deals

 @EndToEndTesting @Skip
Scenario: Test create new Companies in deals page
     Given user click on Companies link
     And user click on create button in Companies page
     When user enter Companies name and description
     And user click on save button in Companies page
     Then user verify creadted new Companies



