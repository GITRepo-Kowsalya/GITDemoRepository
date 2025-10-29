package automation.SeleniumProject.commonTests;

import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import automation.SeleniumProject.CommonUtils.*;
import automation.SeleniumProject.Pages.PageObjectManager;

@Listeners(automation.SeleniumProject.commonTests.ReportListener.class)
public abstract class BaseTest {

    protected WebDriver driver;
    protected PageObjectManager pageObjectManager;
    protected Logger logger = LogManager.getLogger(this.getClass());

    @BeforeSuite(alwaysRun = true)
    public void loadConfig() {
       ConfigReader.loadConfig();
       logger.info("Configuration loaded successfully.");
       System.out.println("Configuration loaded successfully.");
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get(Constants.BASE_URL);
        pageObjectManager = new PageObjectManager(driver);
        logger.info("Driver Initiated");

    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        DriverFactory.quitDriver();
    }

    public WebDriver getDriver() {
        return driver;
    }

    public PageObjectManager getPageObjectManager() {
        return pageObjectManager;
    }
}