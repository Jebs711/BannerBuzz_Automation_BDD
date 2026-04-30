
package testrunners;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import utility.ReportsUtility;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
		plugin = { "pretty", "json:target/jsonReports/cucumber6.json", "rerun:target/rerun.txt" },
		monochrome = true, tags = "@FileReadWrite",
		glue = { "stepdefinitions", "context", "hooks"},
		features = { "src/test/java/features" }
		)


public class Runner6 {
	
	@AfterClass
	public static void getReport() {
		
		ReportsUtility.generateReport();
		
	}

}
