package automation.SeleniumProject.commonTests;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import automation.SeleniumProject.CommonUtils.LoggerManager;
import automation.SeleniumProject.CommonUtils.ExtentManager;
import automation.SeleniumProject.CommonUtils.LogUtil;

import java.time.format.DateTimeFormatter;


public class ReportListener implements ITestListener {

    private static ExtentReports extent;    

    @Override
    public void onStart(ITestContext context) {
    	try {
    	    extent = ExtentManager.getExtent();
    	} catch (Exception e) {
    	    System.out.println("❌ Failed to initialize ExtentReport: " + e.getMessage());
    	}
        LoggerManager.info("🟢 Test Suite started: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());       
        LoggerManager.setTest(test);
        LoggerManager.info("🚀 Test started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LoggerManager.pass("✅ Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LoggerManager.fail("❌ Test failed: " + result.getThrowable());

        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) testClass).getDriver();
            if (driver != null) {
                String screenshotPath = LogUtil.captureScreenshot(result.getMethod().getMethodName(), driver);
                LoggerManager.getTest().addScreenCaptureFromPath(screenshotPath);
                LoggerManager.info("📸 Screenshot captured: " + screenshotPath);
            } else {
                LoggerManager.warn("⚠️ WebDriver is null, cannot capture screenshot");
            }
        } else {
            LoggerManager.warn("⚠️ Test class is not an instance of BaseTest");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LoggerManager.warn("⏭️ Test skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LoggerManager.info("🧾 Flushing report...");
        extent.flush();
       
    }

    // Optional overrides
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override public void onTestFailedWithTimeout(ITestResult result) {}
}