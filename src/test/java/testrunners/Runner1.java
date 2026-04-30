
package testrunners;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import utility.ReportsUtility;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
		plugin = { "pretty", "json:target/jsonReports/cucumber.json", "rerun:target/rerun.txt" },
		monochrome = true, tags = "@InspirationalSignPurchase",
		glue = { "stepdefinitions", "context", "hooks"},
		features = { "src/test/java/features" }
		)


public class Runner1 {
	
	@AfterClass
	public static void getReport() {
		
		ReportsUtility.generateReport();
	}

}
