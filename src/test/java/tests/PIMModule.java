package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import dataProviders.AddEmployeeDataProvider;
import pages.PIMPage;

public class PIMModule extends BaseTest {

	@Test(dataProvider = "addEmployeeData", dataProviderClass = AddEmployeeDataProvider.class, priority = 1)
	public void addNewEmployee(String firstName, String lastName, String middleName) {
		loginAsAdmin();
		PIMPage pim = new PIMPage(driver);
		pim.addEmployee(firstName, middleName, lastName);
		pim.isPersonalDetailsDisplayed();
		pim.isFirstNameDisplayed();

	}

}
