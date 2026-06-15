package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
	WebElement loginLink = driver.findElement(By.linkText("Log in"));
//By loginLink = By.linkText(("Log in"));
	WebElement email = driver.findElement(By.id("Email"));

	WebElement passwordText = driver.findElement(By.id("Password"));

	WebElement loginButton = driver.findElement(By.cssSelector("input.login-button"));

	public LoginPage(WebDriver driver) {
		super(driver);

	}

	public void clickLogin() {
		driver.findElement((By) loginLink).click();
	}

	public void enterEmail(String userEmail) {
		
		type(email, userEmail);               

//		driver.findElement((By) email).sendKeys(userEmail);
	}

	public void enterPassword(String password) {
		type(passwordText, password);
//		driver.findElement((By) passwordText).sendKeys(password);
	}

	public void clickLoginButton() {
		driver.findElement((By) loginButton).click();
	}

	public String getLoginTitle() {
		return driver.getTitle();
	}
	public void login(String userEmail, String password) {
        clickLogin();
        enterEmail(userEmail);
        enterPassword(password);
        clickLoginButton();
    }

}
