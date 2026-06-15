package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;



public class DriverFactory {
public static WebDriver createDriver(String browserName) {
	WebDriver driver = null;
	switch(browserName.toLowerCase())
	{
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
			throw new IllegalArgumentException("Browsername not found");
	
	}
	
	driver.manage().window().maximize();
	
	
	
	return driver;
}


	
}


