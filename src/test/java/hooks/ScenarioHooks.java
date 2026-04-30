package hooks;

import java.net.MalformedURLException;

import dataProvider.ConfigReader;
import factory.BrowserFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ScenarioHooks {

	@Before
	public void init() throws MalformedURLException {

		String browser = ConfigReader.getPropertyValue("browser");
		new BrowserFactory().setUp(browser);
	}

	@After
	public void closeBrowser(Scenario scenario) {

		new BrowserFactory().tearDown(scenario);
	}
}
