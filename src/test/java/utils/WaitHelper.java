package utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitHelper {

	private WebDriverWait wait;

	public WaitHelper(WebDriver driver) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Wait until element is visible
	public WebElement waitForVisibility(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Wait until element is clickable
	public WebElement waitForClickability(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// Wait until element is invisible
	public boolean waitForInvisibility(WebElement element) {
		return wait.until(ExpectedConditions.invisibilityOf(element));
	}

	// Wait until title contains text
	public boolean waitForTitleContains(String title) {
		return wait.until(ExpectedConditions.titleContains(title));
	}

	// Wait until URL contains text
	public boolean waitForUrlContains(String url) {
		return wait.until(ExpectedConditions.urlContains(url));
	}

	// Wait until alert is present
	public void waitForAlert() {
		wait.until(ExpectedConditions.alertIsPresent());
	}
}