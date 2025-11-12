package com.coverFox.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxResultsPage {

	@FindBy(xpath = "")
	private WebElement matchingResults;
	
	
	public CoverFoxResultsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public String getmatchingResultNumber() {
		String result= matchingResults.getText();
		System.out.println("fetching matching results");
		String[] temp=result.split("");
		String finalResult=temp[0];
		return finalResult;
		
	}
}
