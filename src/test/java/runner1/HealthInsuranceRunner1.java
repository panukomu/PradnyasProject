package runner1;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"C:\\Users\\91808\\eclipse-workspace\\31stMay_BDD_coverfox1\\src\\test\\resources\\featureFile1\\multiplesenarios.feature"},
		glue = {"stepDefinitions1", "hooks"},
		plugin ="pretty",
		publish = true,
		tags="@login or @payment",
		dryRun = true
		)

public class HealthInsuranceRunner1 extends AbstractTestNGCucumberTests {

}
