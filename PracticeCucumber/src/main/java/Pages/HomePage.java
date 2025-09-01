package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class HomePage extends BasePage{
	
    By searchBox = By.name("q");
    //Usually we use this ...
    //WebElement searchBox = driver.findElement(By.name("q"));
    //That also works, but has a drawback → the WebElement gets located immediately.
    //If the page reloads or changes, that reference can become stale (StaleElementReferenceException)
	
	
	public void searchproduct(String productname) {
        driver.findElement(searchBox).sendKeys(productname, Keys.ENTER);
	}

}
