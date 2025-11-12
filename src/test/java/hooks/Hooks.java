package hooks;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.Utils.Utility;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


public class Hooks {
      @Before 
      public void lunchBrowser() throws IOException{
   DriverFactory.initBrowser(Utility.readDataFromPropertiesFile("browser"));	  
}
   @After (order=1)
   public void tearDrop() {
	  DriverFactory.getDriver().quit();
	  Reporter.log("closing browser",true);
   }

  
  @AfterStep (order=2)
  public void takeScreenShot(Scenario scenario ) {
	  boolean result = scenario.isFailed();
	  if(result) {
		  byte[] ss=((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
	  scenario.attach(ss, "image/png", scenario.getName());
	  Reporter.log("taking screenshot",true);
	  }
	 
  }
      
}

