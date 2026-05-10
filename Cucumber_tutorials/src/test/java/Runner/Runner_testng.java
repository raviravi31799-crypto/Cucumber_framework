package Runner;
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;



	

	@CucumberOptions(plugin = {"pretty","html:target/cucumber-reports/Cucumber.html"},
			features="src/test/resources/com/feature/Registration_datatable.feature",
			glue={"Stepdefinition"}
		)
	//features and glue are important

	public class Runner_testng extends AbstractTestNGCucumberTests {

	}



