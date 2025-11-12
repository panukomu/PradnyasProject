package com.coverFox.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxHomePage {

	private int a= 10;
	@FindBy(xpath = "//button[text()='Get Started']")
	private WebElement getStartedButton;
	
	
	
	public CoverFoxHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void clickOnGetStartedButton() {
		getStartedButton.click();
		System.out.println("clicking on get startedbutton");
		
	}
	
	
}
