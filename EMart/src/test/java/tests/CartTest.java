package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.CartPage;
import pages.ProductPage;

public class CartTest extends BaseTest{
	@Test
    public void addProductToCart() {

        ProductPage product = new ProductPage(DriverManager.getDriver());

        CartPage cart = new CartPage(DriverManager.getDriver());


        product.searchProduct("Laptop");
        cart.addProductToCart();
}
	@Test
	public void verifyAddProductToCart() {

        ProductPage productPage =
                new ProductPage(DriverManager.getDriver());

        CartPage cartPage =
                new CartPage(DriverManager.getDriver());

        productPage.searchProduct(
                "Build your own computer");

        cartPage.addProductToCart();

        Assert.assertTrue(
                cartPage.getSuccessNotification()
                        .contains("The product has been added"),
                "Product was not added to cart");
}

	 @Test
	    public void verifyShoppingCartOpens() {

	        CartPage cartPage =
	                new CartPage(DriverManager.getDriver());


	        cartPage.openShoppingCart();

	        Assert.assertTrue(
	                cartPage.isCartPageDisplayed(),
	                "Cart page did not open");
	    }
	 @Test
	    public void verifyRemoveProductFromCart() {

	        ProductPage productPage =
	                new ProductPage(DriverManager.getDriver());

	        CartPage cartPage =
	                new CartPage(DriverManager.getDriver());

	        productPage.searchProduct(
	                "Build your own computer");

	        cartPage.addProductToCart();

	        cartPage.openShoppingCart();

	        cartPage.removeProduct();

	        Assert.assertTrue(
	                cartPage.getEmptyCartMessage()
	                        .contains("Your Shopping Cart is empty"),
	                "Product was not removed");
	    }
	 
	 @Test
	    public void verifyCartTotalDisplayed() {

	        ProductPage productPage =
	                new ProductPage(DriverManager.getDriver());

	        CartPage cartPage =
	                new CartPage(DriverManager.getDriver());

	        productPage.searchProduct(
	                "Build your own computer");

	        cartPage.addProductToCart();

	        cartPage.openShoppingCart();

	        Assert.assertFalse(
	                cartPage.getCartTotal().isEmpty(),
	                "Cart total not displayed");
	    }

}
