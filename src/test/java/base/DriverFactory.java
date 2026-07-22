package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver setDriver(String browser) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications", "--incognito", "--start-maximized");

		switch (browser.toLowerCase()) {

		case "chrome":
			driver.set(new ChromeDriver(options));
			break;

		case "firefox":
			driver.set(new FirefoxDriver());
			break;

		case "edge":
			driver.set(new EdgeDriver());
			break;

		default:
			throw new IllegalArgumentException("Invalid browser: " + browser);
		}

		return driver.get();
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {

		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}
}