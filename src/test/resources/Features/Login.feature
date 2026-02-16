Feature:To test login functionality

	Scenario: Check Login is successful with valid credentials

	Given user is on login page
	When user enter username and password
	And click on login button
	Then user is navigated to home page 
	And user click on logout
	Then user is Navigated back to Login Page
	
	Scenario: Check Login is unsuccessful with invalid credentials

	Given user is on login page
	When user enter invalid username and invalid password
	And click on login button
	Then Warning Message
	
	
	Scenario: Check Login is unsuccessful with valid username and invalid password

	Given user is on login page
	When user enter valid username and invalid password
	And click on login button
	Then Warning Message
	
	
	Scenario: Check Login is unsuccessful with invalid username and valid password

	Given user is on login page
	When user enter invalid username and valid password
	And click on login button
	Then Warning Message
	
	Scenario: Check Login is unsuccessful without username and password

	Given user is on login page
	
	And click on login button
	Then Warning Message
	
	