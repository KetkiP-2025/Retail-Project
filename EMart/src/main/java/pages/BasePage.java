package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

	protected WebDriver driver;

	public BasePage(WebDriver driver) {
		this.driver = driver;
	}

	public void type(WebElement ele, String text) {

		ele.clear();
		ele.sendKeys(text);
	}

	public void click(WebElement ele) {

		ele.click();
	}

}
