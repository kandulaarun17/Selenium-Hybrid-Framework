package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.DriverFactory;
import utils.ReportHandler;
import utils.ScreenshotUtility;

public class TestListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {

		ReportHandler.createTest(result.getMethod().getMethodName());
		ReportHandler.info("Test Execution Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		ReportHandler.pass(result.getMethod().getMethodName() + " Test Execution Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String path = ScreenshotUtility.captureScreenshot(DriverFactory.getDriver(),
				result.getMethod().getMethodName());
		ReportHandler.fail(result.getThrowable().toString());
		ReportHandler.addScreenshot(path);
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		ReportHandler.skip(result.getMethod().getMethodName() + " Test Execution Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {

		ReportHandler.flush();
	}
}