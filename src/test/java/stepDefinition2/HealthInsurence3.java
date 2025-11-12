package stepDefinition2;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.pages.CoverFoxAddressDetailspages;
import com.coverFox.pages.CoverFoxHomePage;
import com.coverFox.pages.CoverFoxMemberDetailsPage;
import com.coverFox.pages.CoverFoxResultsPage;
import com.coverFox.pages.coverFoxHealthPlanPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HealthInsurence3 {
	CoverFoxHomePage coverFoxHomePage= new CoverFoxHomePage(DriverFactory.getDriver());
	coverFoxHealthPlanPage coverFoxHealthPlanPage= new coverFoxHealthPlanPage(DriverFactory.getDriver());
	CoverFoxMemberDetailsPage coverFoxMemberDetailsPage=new CoverFoxMemberDetailsPage(DriverFactory.getDriver());
	CoverFoxAddressDetailspages coverFoxAddressDetailspages= new CoverFoxAddressDetailspages(DriverFactory.getDriver());
	CoverFoxResultsPage coverFoxResultsPage= new CoverFoxResultsPage(DriverFactory.getDriver());

	@Given("I am on home page")
	public void i_am_on_home_page() {
		System.out.println("I am on home page");
	}
	@When("I click on get started button")
	public void i_click_on_get_started_button() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("I click on get started button");
		coverFoxHomePage.clickOnGetStartedButton();
	}
	@When("I click on next button")
	public void I_click_on_next_button() throws InterruptedException{
		Thread.sleep(3000);
		System.out.println("I click on next button");
		coverFoxHealthPlanPage.clickOnnextbutton();
	}
	@When("I provide age as {string} and click on next button")
	public void i_provide_age_as_and_i_click_on_next_button(String age) throws EncryptedDocumentException,IOException,InterruptedException{
		Thread.sleep(3000);
		System.out.println("I provide age as"+ age +" and click on next button");
		coverFoxMemberDetailsPage.handleAgeDropDown(age);
		coverFoxMemberDetailsPage.clickOnNextButton();
	}
	@When("I enter pincode as {string},mobileNumber as {string} and click on continue button")
	public void i_enter_pincode_as_mobile_number_as_and_click_on_continue_button(String pincode, String mobilenum)throws EncryptedDocumentException,IOException,InterruptedException{
		Thread.sleep(3000);	
		System.out.println("I enter pincode as"+ pincode +"mobileNumber as " + mobilenum + " click on continue button");
		coverFoxAddressDetailspages.enterpinCode(pincode);
		coverFoxAddressDetailspages.enterMobNum(mobilenum);
		coverFoxAddressDetailspages.clickOnContinueButton();
	//Assert.fail();
	}
		
	@Then("I got matching health Insurance Plans should be displyed as {string}")
	public void i_got_matching_health_insurance_plans_should_be_displyed_as(String results) throws InterruptedException{
		Thread.sleep(3000);	
		System.out.println("I got matching health Insurance Plans should be displyed as " + results +"");
		String actualResults= coverFoxResultsPage.getmatchingResultNumber();
		Reporter.log("actual result is"+actualResults,true);
		
		Reporter.log("Changes by Sagar", true);
	}









	}

