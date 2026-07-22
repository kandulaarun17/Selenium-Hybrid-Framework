package dataProviders;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import utils.ExcelUtility;

public class AddEmployeeDataProvider {

	@DataProvider(name = "addEmployeeData")
	public Object[][] addEmployeeData() throws IOException {
		return ExcelUtility.getTestData("addEmp");
	}
}
