package automation.SeleniumProject.CommonUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LogUtil {	
	
	
	// constructor
//	public LogUtil(WebDriver driver) {
//        this.driver = driver;       
//    }
		
		public static String captureScreenshot(String testName, WebDriver driver) {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmmss");
	        String timestamp = LocalDateTime.now().format(formatter);
	        String filePath = "E:\\to delete\\Screenshots\\" + testName + "_" + timestamp + ".png";

	        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        try {
	            FileHandler.copy(srcFile, new File(filePath));
	            System.out.println("📸 Screenshot saved: " + filePath);
	        } catch (IOException e) {
	            System.out.println("⚠️ Failed to save screenshot: " + e.getMessage());
	        }
			return filePath;
	    }

	}



