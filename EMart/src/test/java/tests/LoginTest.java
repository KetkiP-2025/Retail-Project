package tests;
import org.testng.Assert;

import org.testng.annotations.Test;


import drivers.DriverManager;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void verifyLogin() {

		LoginPage loginPage = new LoginPage(DriverManager.getDriver());

		loginPage.login("testuser@gmail.com", "Password123");

		Assert.assertTrue(DriverManager.getDriver().getTitle().contains("Demo Web Shop"),
				"Page title does not contain 'Demo Web Shop'");
	}
}
