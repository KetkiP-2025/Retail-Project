package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.ProductPage;

public class ProductSearchTest extends BaseTest {
	@Test
	public void searchValidProduct() {

		ProductPage productPage = new ProductPage(DriverManager.getDriver());

		productPage.searchProduct("Laptop");

		Assert.assertTrue(productPage.isProductGridDisplayed("Laptop"), "Product grid is not displayed");

		Assert.assertTrue(productPage.getSearchResultTitle().contains("Search"), "Search page title not displayed");
	}

	@Test
	public void searchInvalidProduct() {

		ProductPage product = new ProductPage(DriverManager.getDriver());

		product.searchProduct("XYZ123");
		Assert.assertTrue(product.getNoSearchResultMessage().contains("No products were found"),
				"Expected no-result message not displayed");
	}

	@Test
	public void searchUsingBlankKeyword() {

		ProductPage productPage = new ProductPage(DriverManager.getDriver());

		productPage.searchProduct("");

		Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("search"), "Search page not opened");
	}
}
