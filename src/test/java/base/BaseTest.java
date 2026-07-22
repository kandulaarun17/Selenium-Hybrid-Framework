package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;
import utils.ConfigReader;

public class BaseTest {

	protected WebDriver driver;

	protected void loginAsAdmin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.AccountLogin("Admin", "admin123");
	}

	@BeforeMethod
	public void setUp() {

		driver = DriverFactory.setDriver(ConfigReader.getProperty("browser"));
		driver.get(ConfigReader.getProperty("testUrl"));
	}

	@AfterMethod
	public void tearDown() {

		if (driver != null) {
			DriverFactory.quitDriver();
		}
	}
}