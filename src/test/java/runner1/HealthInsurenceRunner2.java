package runner1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"G:\\Software Testing\\GIT Practice\\PradnyasProject\\src\\test\\resources\\featureFile1\\multiplesenarios.feature"},
		glue = {"stepDefinitions2","hooks"},
		plugin = {"pretty","html:target/cucumber-reports/reports.html"},
		publish = true, dryRun = false
			)

public class HealthInsurenceRunner2 extends AbstractTestNGCucumberTests{

}
