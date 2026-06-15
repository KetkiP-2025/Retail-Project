package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);

	}

	By registerLink = By.linkText("Register");

	By gender = By.id("gender-male");

	By firstNameText = By.id("FirstName");
	By lastNameText = By.id("LastName");
	By email = By.id("Email");
	By passwordText = By.id("Password");
	By confirmPasswordText = By.id("ConfirmPassword");
	By registerButton = By.id("register-button");

	public void registerUser(String firstname, String lastname, String mail, String password) {

		driver.findElement(registerLink).click();

		driver.findElement(gender).click();
		driver.findElement(firstNameText).sendKeys(firstname);
		driver.findElement(lastNameText).sendKeys(lastname);
		driver.findElement(email).sendKeys(mail);
		driver.findElement(passwordText).sendKeys(password);
		driver.findElement(confirmPasswordText).sendKeys(password);

		driver.findElement(registerButton).click();
	}

	public void registerUserWithPasswordMismatch(String firstName, String lastName, String mail, String password,
			String cpassword) {

	}

	public String getPasswordMismatchError() {

		return driver
				.findElement(By.xpath("//span[contains(text(),'The password and confirmation password do not match')]"))
				.getText();
	}

	public String getFirstNameError() {

		return driver.findElement(By.id("FirstName-error")).getText();
		
	}
	public String getLastNameError() {

		return driver.findElement(By.id("LastName-error")).getText();
	}
	
	public String getConfirmPasswordError() {

		return  driver.findElement(By.id("ConfirmPassword-error")).getText();
	}

	public String getEmailError() {

		return  driver.findElement( By.id("Email-error")).getText();
	}
	  public String getPasswordError() {

	        return driver.findElement(
	        		  By.id("Password-error")).getText();
	    }

	    
	    public String getInvalidEmailError() {

	        return driver.findElement(
	        		 By.xpath("//span[contains(text(),'Wrong email')]")).getText();
	    }

	

	public String getRegistrationSuccessMessage() {

		return driver.findElement(By.className("result")).getText();
	}

	public String getExistingEmailErrorMessage() {

		return driver.findElement(By.xpath("//li[contains(text(),'The specified email already exists')]")).getText();
	}

}
