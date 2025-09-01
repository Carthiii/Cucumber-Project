package StepDefinition;

import java.io.IOException;
import Pages.BasePage;
import Pages.HomePage;
import Pages.SearchResultPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlipcartSteps {
	BasePage basepage=new BasePage();
	HomePage homepage=new HomePage();
	SearchResultPage searchpage=new SearchResultPage();
	
	
	@Given("user is on flipcart home page")
	public void user_is_on_flipcart_home_page() {
		
	}
	@When("user search for a product {string}")
	public void user_search_for_a_product(String productName) {
	    homepage.searchproduct(productName);
	}
    @And("user apply for a brand filter {string}")
	public void user_apply_for_a_brand_filter(String brand) {
		searchpage.applybrandfilter();
	}
	@And("user apply for a price filter {string}")
	public void user_apply_for_a_price_filter(String price) {
		searchpage.applypricefilter();
	}
	@Then("take a screenshot on the filtered product results")
	public void take_a_screenshot_on_the_filtered_product_results() throws IOException, InterruptedException {
		basepage.sleeps();
		searchpage.takescreenshot();
		
	}
}
