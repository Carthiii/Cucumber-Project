package Tests;

import java.io.IOException;
import java.sql.Driver;

import org.openqa.selenium.WebDriver;

import Pages.BasePage;
import Pages.HomePage;
import Pages.SearchResultPage;

public class MainTest {

	WebDriver driver;

	public static void main(String[] args) throws InterruptedException, IOException {

		BasePage base=new BasePage();
		base.initialisebrowser();
		base.waitImplicit();
		
		HomePage home=new HomePage();
		base.waitImplicit();
		home.searchproduct("TV");
		
		SearchResultPage search=new SearchResultPage();
		base.waitImplicit();
		search.applybrandfilter();
		base.waitImplicit();
		search.applypricefilter();
		base.sleeps();
		
	}

}
