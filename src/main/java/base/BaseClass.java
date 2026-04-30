//package base;
//
//import java.net.MalformedURLException;
//
//import org.apache.logging.log4j.Logger;
//import org.junit.BeforeClass;
//import org.openqa.selenium.WebDriver;
//import dataProvider.ConfigReader;
//import factory.BrowserFactory;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.Scenario;
//import utility.LoggerUtility;
//
//public class BaseClass {
//	
//	public WebDriver driver;
//	
//	private static final Logger log = LoggerUtility.getLogger(BaseClass.class);
//	
///*	
//	@BeforeClass
//	public void beforeSuite()
//	{
//		log.info("Initializing suite level setup");
//		// DB or external services setup if needed
//	}
//*/	
//	
//	@Before
//	public void init() throws MalformedURLException {
//		
//		String browser = ConfigReader.getPropertyValue("browser");
//		driver = new BrowserFactory().setUp(browser);	
//	}
//	
//	
//	@After
//	public void closeBrowser(Scenario scenario) {
//		
//		new BrowserFactory().tearDown(scenario);
//		log.info("Browser closed");
//	}
//
//}
