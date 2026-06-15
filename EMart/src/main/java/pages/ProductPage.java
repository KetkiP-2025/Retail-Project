package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {

	public ProductPage(WebDriver driver) {
		super(driver);

	}

	WebElement searchBox = driver.findElement(By.id("small-searchterms"));

	WebElement searchButton = driver.findElement(By.cssSelector("input.search-box-button"));

	public void searchProduct(String productName) {

		searchBox.sendKeys(productName);

		driver.findElement((By) searchButton).click();
	}

	public String getSearchResultTitle() {
		return driver.findElement(By.cssSelector(".page-title")).getText();
	}

	 public boolean isProductGridDisplayed(String productName) {

	        By productLocator =
	                By.xpath("//h2[@class='product-title']/a[contains(text(),'"
	                        + productName + "')]");

	        return driver.findElement(productLocator)
	                .isDisplayed();
	    }
	public String getNoSearchResultMessage() {

		return driver.findElement(By.cssSelector(".no-result")).getText();
	}

}
