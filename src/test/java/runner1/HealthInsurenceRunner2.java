package runner1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"C:\\Users\\91808\\eclipse-workspace\\31stMay_BDD_coverfox1\\src\\test\\resources\\featureFile1\\coverFoxHealthInsurence.feature"},
		glue = {"stepDefinitions2","hooks"},
		plugin = {"pretty","html:target/cucumber-reports/reports.html"},
		publish = true, dryRun = false
			)

public class HealthInsurenceRunner2 extends AbstractTestNGCucumberTests{

}
