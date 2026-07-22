package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryTests implements IRetryAnalyzer {
	private int count = 0;
	private static final int maxCount = 3;

	@Override
	public boolean retry(ITestResult result) {

		if (count < maxCount) {
			count++;
			System.out.println("Retrying " + result.getName() + " : Attempt number: " + count);
			return true;
		}
		return false;
	}

}
