package com.coverFox.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import javax.swing.text.html.parser.Element;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.coverFox.pages.EncryptedDocummentExpectation;

public class Utility {
	public static void scrollIntoView(WebDriver driver,WebElement webElement) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("argument[0],scrollIntoView[true]", webElement);
		System.out.println("scolling into view"+ webElement.getText());
	}
	
	public static void waitForElementExplicity(WebDriver driver,long waitTime,WebElement webElement) {
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofMillis(waitTime));
		wait.until(ExpectedConditions.visibilityOf(webElement));
		System.out.println("waiting  for elelment for"+ waitTime);
	}
	
	public static String readDataFromExcel(String sheetName,int row,int cell) throws EncryptedDocummentExpectation,IOException{
		FileInputStream myFile= new FileInputStream("C:\\Users\\91808\\Desktop\\textData.xlsx");
		Sheet mySheet= WorkbookFactory.create(myFile).getSheet(sheetName);
		String testData= mySheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println("reading data from excel"+ testData);
		return testData;
	}
	
	 public static String readDataFromPropertiesFile(String key) throws IOException{
		 Properties properties=new Properties();
		 FileInputStream myFile= new FileInputStream("C:\\Users\\91808\\eclipse-workspace\\31stMay_BDD_coverfox1\\src\\main\\resources\\config\\config.properties");
		 properties.load(myFile);
		 String value=properties.getProperty(key);
		 System.out.println("reading"+ key+"and value is"+value);
		 return value;
	 }

	 public static void handleDropDownUsingVisibleText(WebElement ageDropDown, String string) {
		 Select select = new Select(ageDropDown);
         select.selectByVisibleText(string);
         System.out.println(" Selected option " + string);}
		
	 }

	
	 
	
	
	
	
	
	

