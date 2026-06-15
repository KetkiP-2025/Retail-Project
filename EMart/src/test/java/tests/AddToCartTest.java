package tests;

import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.CartPage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest {
	@Test
	public void verifyAddToCart() {

		ProductPage productPage = new ProductPage(DriverManager.getDriver());
		productPage.searchProduct("Laptop");

		CartPage cartPage = new CartPage(DriverManager.getDriver());

		cartPage.addProductToCart();
	}
}
