Feature: To check login funtionality of an fb application

Scenario Outline: checking login with valid username and valid password

Given when user launches browser
When user enters valid url
And user enters valid "<username>" and valid "<password>"
Then user clicks login and closes the browser

Examples:
	|username|password|
	|java	 |123|
	|Selenium|456|
	|sql	 |789|
	
	
Scenario: checking login with valid username and valid password

Given when user launches browser
When user enters valid url
And user enters valid username and invalid password
Then user clicks login and closes the browser

Scenario: checking login with valid username and valid password

Given when user launches browser
When user enters valid url
And user enters invalid username and valid password
Then user clicks login and closes the browser