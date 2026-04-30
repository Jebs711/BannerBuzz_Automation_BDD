package stepdefinitions;

import context.ScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class Test_InspirationalNeonSign_Purchase {
	
	private ScenarioContext context;
	
	
	public Test_InspirationalNeonSign_Purchase(ScenarioContext context) {
		this.context = context;
	}
	
	
	@When("I select InspirationalNeonSign product type from the home page")
	public void i_select_inspirational_neon_sign_product_type_from_the_home_page() {
		
		context.productDetailsPage = context.homepage.selectInspirationalNeonSignProduct();
	}
	
	
	@And("I select {string} from available styles")
	public void i_select_from_available_styles(String style) {
		
		context.productDetailsPage.selectStyleForSign(style);
	}

	
	@And("I select various configurations for this sign")
	public void i_select_various_configurations_for_this_sign() {
		
		context.productDetailsPage.configureInspirationalNeonSignProductOptions();
		
	}
	

}
