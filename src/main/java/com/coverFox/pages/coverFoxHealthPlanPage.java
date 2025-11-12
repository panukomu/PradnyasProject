package com.coverFox.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class coverFoxHealthPlanPage {

	@FindBy(className="next-btn")
	private WebElement nextButton;
	
	public coverFoxHealthPlanPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void clickOnnextbutton() {
		nextButton.click();
		System.out.println("clicking on next buttton");
	}
	
}
