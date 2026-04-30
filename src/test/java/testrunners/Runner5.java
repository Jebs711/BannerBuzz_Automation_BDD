
package testrunners;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import utility.ReportsUtility;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
		plugin = { "pretty", "json:target/jsonReports/cucumber5.json", "rerun:target/rerun.txt" },
		monochrome = true, tags = "@CSVReadWrite",
		glue = { "stepdefinitions", "context", "hooks"},
		features = { "src/test/java/features" }
		)


public class Runner5 {
	
	@AfterClass
	public static void getReport() {
		
		ReportsUtility.generateReport();
		
	}

}
