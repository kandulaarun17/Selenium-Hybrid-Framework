package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import utils.WebDriverHelper;

public class BasePage {

	protected WebDriver driver;
	protected WebDriverHelper helper;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		helper = new WebDriverHelper(driver);
	}

}
