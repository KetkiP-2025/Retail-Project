package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
		
	}
	
	WebElement addToCartButton = driver.findElement(By.xpath("//input[contains(@value,'Add to cart')]"));

    public void addProductToCart() {

        driver.findElement((By) addToCartButton).click();
    }

	public String getSuccessNotification() {
		return driver.findElement(
				By.cssSelector(".bar-notification.success")).getText();
	}
	
	
	public void openShoppingCart() {

        driver.findElement(By.cssSelector("span.cart-label")).click();
    }

	public boolean isCartPageDisplayed() {
		return driver.getCurrentUrl()
                .contains("cart");
	}

	public void removeProduct() {
		 driver.findElement(By.name("removefromcart")).click();

	        driver.findElement(By.name("updatecart")).click();
	}

	public String getEmptyCartMessage() {
		 return driver.findElement(
	                By.cssSelector(".order-summary-content")).getText();
	}

	public String getCartTotal() {
		return driver.findElement(
				By.cssSelector(".product-subtotal")).getText();
	}
}

