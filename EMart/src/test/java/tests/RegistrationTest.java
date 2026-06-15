package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.DriverManager;
import pages.RegistrationPage;

public class RegistrationTest extends BaseTest {
	@Test
	public void verifySuccessfulRegistration() {

		RegistrationPage register = new RegistrationPage(DriverManager.getDriver());

		register.registerUser("Demo", "Test", "Tdemo783@gmail.com", "Password123");

		String successMessage = register.getRegistrationSuccessMessage();

		Assert.assertEquals(successMessage, "Your registration completed",
				"Registration success message is incorrect.");
	}

	@Test
	public void verifyExistingEmailRegistration() {

		RegistrationPage register = new RegistrationPage(DriverManager.getDriver());

		register.registerUser("John", "Smith", "existing@gmail.com", "Password123");

		String actualError = register.getExistingEmailErrorMessage();

		Assert.assertTrue(actualError.contains("The specified email already exists"),
				"Expected duplicate email error message was not displayed.");
	}

	@Test
	public void verifyMandatoryFieldValidation() {

		RegistrationPage register = new RegistrationPage(DriverManager.getDriver());

		register.registerUser("", "", "", "");
		Assert.assertEquals(register.getFirstNameError(), "First name is required.");

		Assert.assertEquals(register.getLastNameError(), "Last name is required.");

		Assert.assertEquals(register.getEmailError(), "Email is required.");

		Assert.assertEquals(register.getPasswordMismatchError(), "Password is required.");

		Assert.assertEquals(register.getConfirmPasswordError(), "Password is required.");

	}

	@Test
	public void verifyPasswordMismatch() {

		RegistrationPage register = new RegistrationPage(DriverManager.getDriver());

		register.registerUserWithPasswordMismatch("John", "Smith", "john123@gmail.com", "Password123", "Password456");

		String actualError = register.getPasswordMismatchError();

		Assert.assertEquals(actualError, "The password and confirmation password do not match.");
	}
}
