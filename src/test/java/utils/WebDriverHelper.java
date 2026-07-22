package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverHelper {

	private WebDriver driver;
	private WaitHelper waitHelper;

	public WebDriverHelper(WebDriver driver) {
		this.driver = driver;
		this.waitHelper = new WaitHelper(driver);
	}

	// Click
	public void click(WebElement element) {
		waitHelper.waitForClickability(element).click();
	}

	// Enter Text
	public void type(WebElement element, String text) {
		WebElement ele = waitHelper.waitForVisibility(element);
		ele.clear();
		ele.sendKeys(text);
	}

	// Get Text
	public String getText(WebElement element) {
		return waitHelper.waitForVisibility(element).getText();
	}

	// Is Displayed
	public boolean isDisplayed(WebElement element) {
		return waitHelper.waitForVisibility(element).isDisplayed();
	}

	// Dropdown by Visible Text
	public void selectByVisibleText(WebElement element, String text) {
		Select select = new Select(waitHelper.waitForVisibility(element));
		select.selectByVisibleText(text);
	}

	// Dropdown by Value
	public void selectByValue(WebElement element, String value) {
		Select select = new Select(waitHelper.waitForVisibility(element));
		select.selectByValue(value);
	}

	// Dropdown by Index
	public void selectByIndex(WebElement element, String value) {
		Select select = new Select(waitHelper.waitForVisibility(element));
		select.selectByContainsVisibleText(value);
	}

	// JavaScript Click
	public void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	// Scroll to Element
	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	// Mouse Hover
	public void mouseHover(WebElement element) {
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}

	// Double Click
	public void doubleClick(WebElement element) {
		Actions actions = new Actions(driver);
		actions.doubleClick(element).perform();
	}

	// Right Click
	public void rightClick(WebElement element) {
		Actions actions = new Actions(driver);
		actions.contextClick(element).perform();
	}
}