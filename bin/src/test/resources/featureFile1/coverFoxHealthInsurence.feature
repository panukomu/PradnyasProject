Feature: CoverFox HealthInsurance test
Scenario: validate Coverfox Halth Insureance for single person
Given I am on home page
When I click on get started button
And I click on next button
And I provide age as "27" and click on next button
And I enter pincode as "416203",mobileNumber as "8888888888" and click on continue button
Then I got matching health Insurance Plans