package stepdefinitions;

import constants.GlobalConstants;
import context.ScenarioContext;
import factory.BrowserFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import utility.CSVFileUtility;
import utility.ExcelFileUtility;

public class Test_BannerBuzz_Steps {

	private ScenarioContext context;

	public Test_BannerBuzz_Steps(ScenarioContext context) {
		this.context = context;
	}

	
	@Given("I am on the Bannerbuzz home page")
	public void i_am_on_the_bannerbuzz_home_page() {

		context.homepage = new HomePage(BrowserFactory.getDriver());
		context.homepage.navigateToHomePage();
	}
	

	@Given("I navigate to {string}")
	public void i_navigate_to(String productUrl) {

		context.productDetailsPage = new ProductDetailsPage(BrowserFactory.getDriver());
		context.productDetailsPage.navigateToProductDetailsPage(productUrl);
	}
	

	@Then("I extract price of {string} and write back to the {string} file")
	public void i_extract_price_of_and_write_back_to_the_file(String productName, String fileType) {
		
		String price = context.productDetailsPage.getProductPrice();
		
		if (fileType.toLowerCase().contains(GlobalConstants.EXCEL_FILETYPE)) {
			ExcelFileUtility.writeProductPrice(productName, price);
		} else if (fileType.toLowerCase().contains(GlobalConstants.CSV_FILETYPE)) {
			CSVFileUtility.writeToCSV(productName, price);
		}
	}
	

	@Then("I redirected to Product Listing Page")
	public void i_redirected_to_product_listing_page() {

		context.productListingPage.verifyProductListingPageIsLoaded();
	}

	@Then("I redirected to ProductDetails Page")
	public void i_redirected_to_product_details_page() {

		context.productDetailsPage.verifyProductDetailsPageIsLoaded();
	}
	

	@And("I add to cart this item, increase the quantity to {string} and click on Go To Cart")
	public void i_add_to_cart_this_item_increase_the_quantity_to_and_click_on_go_to_cart(String quantity) {

		context.checkoutPage = context.productDetailsPage.addItemsToCart(Integer.parseInt(quantity));
	}

	
	@And("I proceed to checkout and place the order")
	public void i_proceed_to_checkout_and_place_the_order() {

		context.checkoutPage.placeOrder();
	}
}
