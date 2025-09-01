package Pages;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class SearchResultPage extends BasePage{
	
	String samsung="//div[text()='Samsung']";
	String price="//div[contains(text(),'Price -- Low to High')]";
	
	public void applybrandfilter() {
		driver.findElement(By.xpath(samsung)).click();
		
	}
	
	public void applypricefilter() {
		driver.findElement(By.xpath(price)).click();
		
	}
	
	public void takescreenshot() throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourse=ts.getScreenshotAs(OutputType.FILE);
		File path=new File("C:\\Users\\karth\\Downloads\\Screenshot\\shot.png");
		FileUtils.copyFile(sourse, path);
	}
	
	

}
