package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.LoggerHandler;
import utils.ReportHandler;
import utils.ScreenshotUtility;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[contains(@placeholder,'Username')]")
	private WebElement userName;

	@FindBy(xpath = "//input[contains(@placeholder,'Password')]")
	private WebElement password;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	private WebElement loginBtn;

	@FindBy(xpath = "//h6[normalize-space()='Dashboard']")
	private WebElement dashboard;

	@FindBy(xpath = "//p[normalize-space()='Invalid credentials']")
	private WebElement errorMessage;

	@FindBy(xpath = "//span[normalize-space()='Required']")
	private List<WebElement> requiredMessages;

	public void enterUserName(String username) {
		helper.type(userName, username);
		ReportHandler.info("Entered Username : " + username);
		LoggerHandler.log.info("Entered Username : {}", username);
	}

	public void enterPassword(String pwd) {
		helper.type(password, pwd);
		ReportHandler.info("Entered Password");
		LoggerHandler.log.info("Entered Password");
	}

	public void clickLoginButton() {
		helper.click(loginBtn);
		ReportHandler.info("Clicked Login button");
		LoggerHandler.log.info("Clicked Login button");
	}

	public void AccountLogin(String username, String password) {

		ReportHandler.info("Starting Login Process");
		LoggerHandler.log.info("Starting Login Process");

		enterUserName(username);
		enterPassword(password);
		clickLoginButton();

		ReportHandler.info("Login action completed");
		LoggerHandler.log.info("Login action completed");
	}

	public boolean isDashboardDisplayed() {

		LoggerHandler.log.info("Verifying Dashboard");
		ReportHandler.info("Verifying Dashboard");

		boolean status = helper.isDisplayed(dashboard);

		if (status) {
			ReportHandler.pass("Dashboard displayed successfully");
			LoggerHandler.log.info("Dashboard displayed successfully");

			String path = ScreenshotUtility.captureScreenshot(driver, "Dashboard");
			ReportHandler.addScreenshot(path);
		}

		return status;
	}

	public boolean isErrorMessageDisplayed() {

		LoggerHandler.log.info("Verifying Invalid Credentials message");
		ReportHandler.info("Verifying Invalid Credentials message");

		return helper.isDisplayed(errorMessage);
	}

	public boolean isRequiredMessageDisplayed() {

		LoggerHandler.log.info("Verifying Required field validation");
		ReportHandler.info("Verifying Required field validation");

		return requiredMessages.size() == 2;
	}
}