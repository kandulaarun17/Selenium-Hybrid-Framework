package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.LoggerHandler;
import utils.ReportHandler;
import utils.ScreenshotUtility;

public class PIMPage extends BasePage {

	public PIMPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "(//span[normalize-space()='PIM'])[1]")
	WebElement pim;

	@FindBy(xpath = "//a[normalize-space()='Add Employee']")
	WebElement addEmp;

	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement firstName;

	@FindBy(xpath = "//input[@placeholder='Middle Name']")
	WebElement middleName;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement lastName;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement saveBtn;

	@FindBy(xpath = "//h6[normalize-space()='Personal Details']")
	WebElement personalInfo;

	public void clickPIM() {
		helper.click(pim);
		ReportHandler.info("Clicked PIM Menu");
		LoggerHandler.log.info("Clicked PIM Menu");
	}

	public void clickAddEmployee() {
		helper.click(addEmp);
		ReportHandler.info("Clicked Add Employee");
		LoggerHandler.log.info("Clicked Add Employee");
	}

	public void enterFirstName(String fname) {
		helper.type(firstName, fname);
		ReportHandler.info("Entered First Name : " + fname);
		LoggerHandler.log.info("Entered First Name : " + fname);
	}

	public void enterMiddleName(String mname) {
		helper.type(middleName, mname);
		ReportHandler.info("Entered Middle Name : " + mname);
		LoggerHandler.log.info("Entered Middle Name : " + mname);
	}

	public void enterLastName(String lname) {
		helper.type(lastName, lname);
		ReportHandler.info("Entered Last Name : " + lname);
		LoggerHandler.log.info("Entered Last Name : " + lname);
	}

	public void clickSaveButton() {
		helper.click(saveBtn);
		ReportHandler.info("Clicked Save Button");
		LoggerHandler.log.info("Clicked Save Button");
	}

	public void addEmployee(String fname, String mname, String lname) {

		ReportHandler.info("Starting Add Employee Process");
		LoggerHandler.log.info("Starting Add Employee Process");

		clickPIM();
		clickAddEmployee();
		enterFirstName(fname);
		enterMiddleName(mname);
		enterLastName(lname);
		clickSaveButton();

		ReportHandler.info("Add Employee Process Completed");
		LoggerHandler.log.info("Add Employee Process Completed");
	}

	public boolean isPersonalDetailsDisplayed() {

		if (helper.isDisplayed(personalInfo)) {

			ReportHandler.pass("Employee added successfully. Personal Details page displayed.");
			LoggerHandler.log.info("Employee added successfully.");

			ReportHandler.addScreenshot(ScreenshotUtility.captureScreenshot(driver, "EmployeeAdded"));

			return true;
		}

		ReportHandler.fail("Employee was not added successfully.");
		LoggerHandler.log.error("Employee addition failed.");

		return false;
	}

	public boolean isFirstNameDisplayed() {

		ReportHandler.info("Verifying First Name field");
		LoggerHandler.log.info("Verifying First Name field");

		return helper.isDisplayed(firstName);
	}
}