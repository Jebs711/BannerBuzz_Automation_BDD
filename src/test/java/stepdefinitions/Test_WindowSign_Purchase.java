package stepdefinitions;

import context.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class Test_WindowSign_Purchase {
	
	private ScenarioContext context;
	
	public Test_WindowSign_Purchase(ScenarioContext context) {
		this.context = context;
	}
	
	
	@When("I select WindowSign product type from the home page")
	public void i_select_window_sign_product_type_from_the_home_page() {
	    
		context.productListingPage = context.homepage.selectWindowSignProduct();
	}
	

	@Then("I select {string} from Listing Page")
	public void i_select_from_listing_page(String string) {
	    
		context.productDetailsPage = context.productListingPage.selectWindowSignProductOnListingPage();
	}
	
	
	@Then("I select various configurations for this Window sign")
	public void i_select_various_configurations_for_this_window_sign() {
	    
		context.productDetailsPage.configureWindowSignProductOptions();   
	}

	@Then("I click on Design Method and Upload Artwork")
	public void i_click_on_design_method_and_upload_artwork() {
	    
		context.productDetailsPage.UploadArtWorkForWindowSign();
	}
	



	

}
