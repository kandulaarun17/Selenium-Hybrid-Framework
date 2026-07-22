package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import dataProviders.LoginDataProvider;
import pages.LoginPage;

public class LoginModule extends BaseTest {

	@Test(dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class, priority = 1)
	public void validlogin(String username, String password) {
		LoginPage lp = new LoginPage(driver);
		lp.AccountLogin(username, password);
		Assert.assertTrue(lp.isDashboardDisplayed());

	}

	@Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class, priority = 2)
	public void invalidLogin(String username, String password) {
		LoginPage lp = new LoginPage(driver);
		lp.AccountLogin(username, password);
		Assert.assertTrue(lp.isErrorMessageDisplayed());

	}

	@Test(dataProvider = "invalidUsernameData", dataProviderClass = LoginDataProvider.class, priority = 3)
	public void invalidUsername(String username, String password) {
		LoginPage lp = new LoginPage(driver);
		lp.AccountLogin(username, password);
		Assert.assertTrue(lp.isErrorMessageDisplayed());

	}

	@Test(dataProvider = "invalidPasswordData", dataProviderClass = LoginDataProvider.class, priority = 4)
	public void invalidPassword(String username, String password) {
		LoginPage lp = new LoginPage(driver);
		lp.AccountLogin(username, password);
		Assert.assertTrue(lp.isErrorMessageDisplayed());

	}

	@Test(dataProvider = "emptyCredentials", dataProviderClass = LoginDataProvider.class, priority = 5)
	public void emptyCredentialsLogin(String username, String password) {
		LoginPage lp = new LoginPage(driver);
		lp.AccountLogin(username, password);
		Assert.assertTrue(lp.isRequiredMessageDisplayed());

	}

}
