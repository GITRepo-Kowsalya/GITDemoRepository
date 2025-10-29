package automation.SeleniumProject.CommonUtils;

public class RetryTest implements org.testng.IRetryAnalyzer {
	private int retryCount = 0;
	private static final int maxRetryCount = 2; // Set the maximum number of retries

	@Override
	public boolean retry(org.testng.ITestResult result) {
		if (retryCount < maxRetryCount) {
			retryCount++;
			return true; // Retry the test
		}
		return false; // Do not retry the test
	}

}
