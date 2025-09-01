package StepDefinition;


import Pages.BasePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;


public class Hooks {

	BasePage basepage=new BasePage();

	@Before
	public void setup() {
		basepage.initialisebrowser();
	}
	
	@After
	public void teardown() {
		//basepage.quitDriver();
	}
}
