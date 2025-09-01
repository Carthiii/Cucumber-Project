package Pages;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	public static WebDriver driver;
	public static Properties prop;
	public static WebDriverWait wait;
	
	public BasePage() {
		try {
			prop=new Properties();
			FileInputStream fiile=new FileInputStream("src\\test\\resources\\config.properties");
			prop.load(fiile);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void initialisebrowser() {
		if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:\\selenium\\driver\\chromedriver.exe"); 
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.get(prop.getProperty("url"));
		
	}
	
	public void loginPopup() {
		try {
			WebElement close = driver.findElement(By.xpath("//span[contains(text(),'✕')]"));
			close.click();
		} catch (Exception e) {
			System.out.println("No Login Popup");
		}
	}
	
	public void waitImplicit() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	public void sleeps() throws InterruptedException {
		Thread.sleep(5000);
	}
	
	public void quitDriver() {
		driver.close();
	}
	
	
	

}
