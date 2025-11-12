package stepDefinitions1;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HealthInsurance1 {
	@Given("I am on home page")
	public void i_am_on_home_page() {
		System.out.println("I am on home page");
	}
	@Given("I login to application")
	public void I_login_to_application() {
		System.out.println("I login to application");
	}
	
	@When("I click on get started button")
	public void i_click_on_get_started_button() {
		System.out.println("I click on get started button");
	}
	@When("I click on next button")
	public void I_click_on_next_button() {
		System.out.println("I click on next button");	
	}
	@When("I provide age as {string} and click on next button")
	public void i_provide_age_as_and_i_click_on_next_button(String age) {
		 System.out.println("I provide age as"+ age +" and click on next button");
	}
	@When("I enter pincode as {string},mobileNumber as {string} and click on continue button")
	 public void i_enter_pincode_as_mobile_number_as_and_click_on_continue_button(String pincode, String mobilenum) {
		System.out.println("I enter pincode as"+ pincode +"mobileNumber as " + mobilenum + " click on continue button");
	}	
	
	@Then("I got matching health Insurance Plans should be displyed as {string}")
	public void i_got_matching_health_insurance_plans_should_be_displyed_as(String results) {
		System.out.println("I got matching health Insurance Plans should be displyed as " + results +"");
	}
    
	@When("I click on carInsurence button")
	public void I_click_on_carInsurence_botton() {
		System.out.println("I click on carInsurence button");
	}
	@When("I provide valid RTO number and click on view quotes button")
	public void I_provide_valid_RTO_number_and_click_on_view_quotes_button() {
     System.out.println("I provide valid RTO number and click on view quotes button");
	}
	@When("I provide valid details and click on view quotes button")
	public void I_provide_valid_details_and_click_on_view_quotes_button() {
		System.out.println("I provide valid details and click on view quotes button");
	}
	@Then("I should get plan details")
	public void I_should_get_plan_details() {
		System.out.println("I should get plan details");
	}
	@When("I click on bikeInsurence button")
	public void I_click_on_bikeInsurence_botton() {
		System.out.println("I click on bikeInsurence button");
	}
	
	
	
}


