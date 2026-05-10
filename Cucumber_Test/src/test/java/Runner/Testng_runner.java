package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(plugin = {"pretty","html:target/cucumber-reports/Cucumber.html"},
		features="src/test/resources/com/feature/login_scenariooutline.feature",
		glue={"Stepdefinition"}
	)
//features and glue are important

public class Testng_runner extends AbstractTestNGCucumberTests {

}
