
package testrunners;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import utility.ReportsUtility;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
		plugin = { "pretty", "json:target/jsonReports/cucumber2.json", "rerun:target/rerun.txt" },
		monochrome = true, tags = "@WindowSignPurchase",
		glue = { "stepdefinitions", "context", "hooks"},
		features = { "src/test/java/features" }
		)


public class Runner2 {
	
	@AfterClass
	public static void getReport() {
		
		ReportsUtility.generateReport();
		
	}

}
