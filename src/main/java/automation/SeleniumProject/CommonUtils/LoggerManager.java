package automation.SeleniumProject.CommonUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class LoggerManager {

    private static final Logger logger = LogManager.getLogger(LoggerManager.class);
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void info(String message) {
        logger.info(message);
        if (getTest() != null) getTest().info(message);
    }

    public static void pass(String message) {
        logger.info("PASS: " + message);
        if (getTest() != null) getTest().pass(message);
    }

    public static void fail(String message) {
        logger.error("FAIL: " + message);
        if (getTest() != null) getTest().fail(message);
    }

    public static void warn(String message) {
        logger.warn("WARN: " + message);
        if (getTest() != null) getTest().warning(message);
    }


}
