package dataProviders;

import java.io.IOException;
import org.testng.annotations.DataProvider;
import utils.ExcelUtility;

public class LoginDataProvider {

	@DataProvider(name = "validLoginData")
	public Object[][] validLoginData() throws IOException {
		return ExcelUtility.getTestData("validLogin");
	}

	@DataProvider(name = "invalidLoginData")
	public Object[][] invalidLoginData() throws IOException {
		return ExcelUtility.getTestData("invalidLogin");
	}

	@DataProvider(name = "invalidUsernameData")
	public Object[][] invalidUsernameData() throws IOException {
		return ExcelUtility.getTestData("invalidUsername");
	}

	@DataProvider(name = "invalidPasswordData")
	public Object[][] invalidPasswordData() throws IOException {
		return ExcelUtility.getTestData("invalidPassword");
	}

	@DataProvider(name = "emptyCredentials")
	public Object[][] emptyCredentials() throws IOException {
		return ExcelUtility.getTestData("emptyCredentials");
	}

}