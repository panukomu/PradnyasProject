Feature: multiple data test for coverfox HelthInsurence

Scenario Outline: TC01:validate Coverfox Halth Insureance for single person with multiple test
Given I am on home page
When I click on get started button
And I click on next button
And I provide age as "<age>" and click on next button
And I enter pincode as "<pincode>",mobileNumber as "<mobNUM>" and click on continue button
Then I got matching health Insurance Plans should be displyed as "<results>"
Examples:
|age|pincode|mobilenum|results|
|20|416203|1111111111|15|
|21|416204|2222222222|25|
|22|416205|3333333333|30|
