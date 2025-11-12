package login;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"C:\\Users\\91808\\eclipse-workspace\\31stMay_BDD_coverfox1\\src\\test\\resources\\featureFile1\\gmail.feature"},
		glue = {"stepDefinitions1"},
		plugin = "pretty",
		publish = true
		)
public class Gmail extends AbstractTestNGCucumberTests {

}
