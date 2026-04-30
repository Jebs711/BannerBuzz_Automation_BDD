
package testrunners;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import utility.ReportsUtility;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
		plugin = { "pretty", "json:target/jsonReports/rerun.json", "rerun:target/rerun.txt" },
		monochrome = true,
		glue = { "stepdefinitions", "context", "hooks"},
		features = { "@target/rerun.txt"}  // @ means "read locations from this file"
		)


public class RetryRunner {
	
	@AfterClass
	public static void getReport() {
		
		ReportsUtility.generateReport();
		
	}
}
