package pages;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class CheckoutPage extends BasePage {
	private WebDriver driver;
	private WebDriverWait wait;

	public CheckoutPage(WebDriver driver) {
		super(driver);
	    this.driver = driver;
	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}


	

	
	WebElement termsCheckBox = driver.findElement(By.id("termsofservice"));

	WebElement checkoutBtn = driver.findElement(By.id("checkout"));
	By cashOnDelivery = By.id("paymentmethod_0");

	public void checkout() {

		driver.findElement((By) termsCheckBox).click();

		driver.findElement((By) checkoutBtn).click();
	}

	public void acceptTermsAndConditions() {
		driver.findElement(By.id("termsofservice")).click();

	}

	public void clickCheckout() {
		driver.findElement(By.id("checkout")).click();
	}

	public boolean isCheckoutPageDisplayed() {
		return driver.getCurrentUrl().contains("onepagecheckout");
	}

	public void continueBillingAddress() {
		driver.findElement(By.cssSelector("#billing-buttons-container input.button-1")).click();
	}

	public void continueShippingAddress() {
		driver.findElement(By.cssSelector("#shipping-buttons-container input.button-1")).click();
	}

	public void continueShippingMethod() {
		driver.findElement(By.cssSelector("#shipping-method-buttons-container input.button-1")).click();
	}

	public void continuePaymentMethod() {
		driver.findElement(By.cssSelector("#payment-method-buttons-container input.button-1")).click();
	}

	public void continuePaymentInformation() {
		driver.findElement(By.cssSelector("#payment-info-buttons-container input.button-1")).click();
	}

	public void clickConfirmOrder() {
		driver.findElement(By.cssSelector("#confirm-order-buttons-container input.button-1")).click();
	}

	public void selectCashOnDelivery() {

		By cashOnDeliveryLocator = By.xpath("//label[contains(text(),'Cash On Delivery')]/preceding-sibling::input");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(cashOnDeliveryLocator)).click();
	}

	public void completeCheckout() {

		continueBillingAddress();

		continueShippingAddress();

		continueShippingMethod();

		continuePaymentMethod();

		continuePaymentInformation();

		clickConfirmOrder();
	}

	public String getOrderSuccessMessage() {
		return driver.findElement(By.cssSelector(".order-completed .title")).getText();

	}

	public int getAvailablePaymentMethods() {
		return driver.findElements(By.name("paymentmethod")).size();
	}

	public void selectPaymentMethod(String paymentMethod) {
		By paymentMethodLocator = By.xpath(
				"//label[contains(normalize-space(),'" + paymentMethod + "')]/preceding-sibling::input[@type='radio']");

		wait.until(ExpectedConditions.elementToBeClickable(paymentMethodLocator)).click();
	}

	public boolean isPaymentMethodSelected(String string) {
		return driver.findElement(By.id("paymentmethod_0")).isSelected();
	}

	public boolean isConfirmOrderButtonDisplayed() {
		 return wait.until(
		            ExpectedConditions.visibilityOfElementLocated(
		            		By.cssSelector(
		                            "#confirm-order-buttons-container input.button-1"))).isDisplayed();
	}

}
