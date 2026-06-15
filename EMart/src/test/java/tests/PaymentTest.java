package tests;


	import org.testng.Assert;
	import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.CartPage;
	import pages.CheckoutPage;
	import pages.LoginPage;
	import pages.ProductPage;

	public class PaymentTest extends BaseTest {

	    private final String EMAIL = "testuser@gmail.com";
	    private final String PASSWORD = "Password123";

	    private CheckoutPage navigateToPaymentMethodPage() {

	        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
	        ProductPage productPage = new ProductPage(DriverManager.getDriver());
	        CartPage cartPage = new CartPage(DriverManager.getDriver());
	        CheckoutPage checkoutPage = new CheckoutPage(DriverManager.getDriver());

	        loginPage.login(EMAIL, PASSWORD);

	        productPage.searchProduct("Build your own computer");

	        cartPage.addProductToCart();

	        Assert.assertTrue(
	                cartPage.getSuccessNotification()
	                        .contains("The product has been added"),
	                "Product was not added to cart");

	        cartPage.openShoppingCart();

	        checkoutPage.acceptTermsAndConditions();

	        checkoutPage.clickCheckout();

	        checkoutPage.continueBillingAddress();

	        checkoutPage.continueShippingAddress();

	        checkoutPage.continueShippingMethod();

	        return checkoutPage;
	    }

	    @Test
	    public void verifyPaymentMethodsAvailable() {

	        CheckoutPage checkoutPage =
	                navigateToPaymentMethodPage();

	        Assert.assertTrue(
	                checkoutPage.getAvailablePaymentMethods() > 0,
	                "No payment methods available");
	    }

	    @Test
	    public void verifyCashOnDeliverySelection() {

	        CheckoutPage checkoutPage =
	                navigateToPaymentMethodPage();

	        checkoutPage.selectPaymentMethod(
	                "Cash On Delivery");

	        Assert.assertTrue(
	                checkoutPage.isPaymentMethodSelected(
	                        "Cash On Delivery"),
	                "Cash On Delivery is not selected");
	    }

	    @Test
	    public void verifyCreditCardSelection() {

	        CheckoutPage checkoutPage =
	                navigateToPaymentMethodPage();

	        checkoutPage.selectPaymentMethod(
	                "Credit Card");

	        Assert.assertTrue(
	                checkoutPage.isPaymentMethodSelected(
	                        "Credit Card"),
	                "Credit Card is not selected");
	    }

	    @Test
	    public void verifyCashOnDeliveryOrderPlacement() {

	        CheckoutPage checkoutPage =
	                navigateToPaymentMethodPage();

	        checkoutPage.selectPaymentMethod(
	                "Cash On Delivery");

	        checkoutPage.continuePaymentMethod();

	        checkoutPage.continuePaymentInformation();

	        Assert.assertTrue(
	                checkoutPage.isConfirmOrderButtonDisplayed(),
	                "Confirm Order button is not displayed");

	        checkoutPage.clickConfirmOrder();

	        Assert.assertEquals(
	                checkoutPage.getOrderSuccessMessage(),
	                "Your order has been successfully processed!",
	                "Order placement failed");
	    }

	    

	    @Test
	    public void verifyPaymentSuccessMessage() {

	        CheckoutPage checkoutPage =
	                navigateToPaymentMethodPage();

	        checkoutPage.selectPaymentMethod(
	                "Cash On Delivery");

	        checkoutPage.continuePaymentMethod();

	        checkoutPage.continuePaymentInformation();

	        checkoutPage.clickConfirmOrder();

	        Assert.assertTrue(
	                checkoutPage.getOrderSuccessMessage()
	                        .contains("successfully processed"),
	                "Payment success message not displayed");
	    }
	}


