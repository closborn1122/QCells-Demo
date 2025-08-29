package testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		features = "src/test/resources/features/", 
		
		glue = "steps",

		dryRun = false, 
		
		monochrome = false,

		tags = "@GetStarted",

		plugin = { "pretty", "html:target/cucumber-default-report.html", "json:target/cucumber.json" }

)
public class TestRunner {
}
