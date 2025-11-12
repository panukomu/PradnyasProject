package com.coverFox.pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverFoxAddressDetailspages {
   @FindBy(className= "mp-input-text")
   private WebElement pincodefield;
   @FindBy(id="want-expart")
   private WebElement mobNumField;
   @FindBy(className="next-btn")
   private WebElement continuebutton;
   
   public CoverFoxAddressDetailspages(WebDriver driver) {
	   PageFactory.initElements(driver,this);
	    }
   public void enterpinCode(String pinCode) throws EncryptedDocumentException, IOException{
	   pincodefield.sendKeys(pinCode);
	   System.out.println("entering pin Code....value is" + pinCode );
   }
   public void enterMobNum(String mobNumb) {
	   mobNumField.sendKeys(mobNumb);
	   System.out.println("entering pin Code....value is" + mobNumb);
   }
    public void clickOnContinueButton() {
    	continuebutton.click();
    	System.out.println("click on continue button");
    	
    }
    
}


