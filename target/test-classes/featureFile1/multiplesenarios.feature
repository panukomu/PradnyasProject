Feature: coverfox Health Insurence test
Background:
Given I am on home page
Given I login to application

@login
Scenario: TC01: To validete coverfox health insurence for single person
When I click on get started button
And I click on next button
And I provide age as "33" and click on next button
And I enter pincode as "416203",mobileNumber as "11111111111" and click on continue button
Then I got matching health Insurance Plans should be displyed as "44"

@payment
Scenario: TC02: Validate coverfox car insurence
When I click on carInsurence button
And I provide valid RTO number and click on view quotes button
And I provide valid details and click on view quotes button
Then I should get plan details

@policy
Scenario: TC03:  To validates coverfox bike insurence
When I click on bikeInsurence button
And I provide valid RTO number and click on view quotes button
And I provide valid details and click on view quotes button
Then I should get these plan details