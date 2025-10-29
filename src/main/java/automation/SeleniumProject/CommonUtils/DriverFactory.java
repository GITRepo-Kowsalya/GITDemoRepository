package automation.SeleniumProject.CommonUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    
    public static void initDriver() {
        String browser = System.getProperty("browser")!=null ? System.getProperty("browser"): ConfigReader.get("browser");
		try {		
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driverThread.set(new ChromeDriver());
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driverThread.set(new EdgeDriver());
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driverThread.set(new FirefoxDriver());
                break;
            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }
		} catch (Exception e) {
			throw new RuntimeException("Failed to initialize the browser driver: " + e.getMessage());
		}
		System.out.println("Initializing browser: " + browser);
        getDriver().manage().window().maximize();
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    public static void quitDriver() {
    	WebDriver driver = getDriver();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
        } else {
            System.out.println("⚠️ WebDriver is null in quitDriver(), skipping quit.");
        }

    }
}