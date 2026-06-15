package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductPage;

public class CheckOutTest extends BaseTest{
	@Test
    public void verifyCheckoutPageNavigation() {

        CartPage cartPage = new CartPage(DriverManager.getDriver());
        CheckoutPage checkoutPage =
                new CheckoutPage(DriverManager.getDriver());

        cartPage.openShoppingCart();

        checkoutPage.acceptTermsAndConditions();

        checkoutPage.clickCheckout();

        Assert.assertTrue(
                checkoutPage.isCheckoutPageDisplayed(),
                "Checkout page not displayed");
    }
	  @Test
	    public void verifyCashOnDeliveryCheckout() {

	        ProductPage productPage =
	                new ProductPage(DriverManager.getDriver());

	        CartPage cartPage =
	                new CartPage(DriverManager.getDriver());

	        CheckoutPage checkoutPage =
	                new CheckoutPage(DriverManager.getDriver());

	        productPage.searchProduct(
	                "Build your own computer");

	        cartPage.addProductToCart();

	        cartPage.openShoppingCart();

	        checkoutPage.acceptTermsAndConditions();

	        checkoutPage.clickCheckout();

	        checkoutPage.continueBillingAddress();

	        checkoutPage.continueShippingAddress();

	        checkoutPage.continueShippingMethod();

	        checkoutPage.selectCashOnDelivery();

	        checkoutPage.continuePaymentMethod();

	        checkoutPage.continuePaymentInformation();

	        checkoutPage.clickConfirmOrder();

	        Assert.assertEquals(
	                checkoutPage.getOrderSuccessMessage(),
	                "Your order has been successfully processed!",
	                "Order was not placed successfully");
	    }

	   

	    @Test
	    public void verifyOrderSuccessMessage() {

	        CheckoutPage checkoutPage =
	                new CheckoutPage(DriverManager.getDriver());

	        Assert.assertTrue(
	                checkoutPage.getOrderSuccessMessage()
	                        .contains("successfully processed"),
	                "Success message not displayed");
	    }

	    @Test
	    public void verifyTermsAndConditionsMandatory() {

	        CartPage cartPage =
	                new CartPage(DriverManager.getDriver());

	        CheckoutPage checkoutPage =
	                new CheckoutPage(DriverManager.getDriver());

	        cartPage.openShoppingCart();

	        checkoutPage.clickCheckout();

	        String alertText =
	        		DriverManager.getDriver().switchTo().alert().getText();

	        Assert.assertEquals(
	                alertText,
	                "Please accept the terms of service before the next step.",
	                "Terms and Conditions validation failed");

	        DriverManager.getDriver().switchTo().alert().accept();
	    }
	}


