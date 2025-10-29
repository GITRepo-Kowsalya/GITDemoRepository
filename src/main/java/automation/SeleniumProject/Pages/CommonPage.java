package automation.SeleniumProject.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonPage {
	static WebDriver driver;
	static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	// constructor
	public CommonPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);        
    }
	
// wait wrapper methods	
	public static void WaitforElementVisible(WebElement element) {		
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public static void WaitforElementNotVisible(WebElement element) {		
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	public static void WaitforElementClick(WebElement element) {		
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public static void WaitforElementSelected(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeSelected(element));
	}
//element wrapper methods
	
	public WebElement findElement (By element) {
		return driver.findElement(element);
		
	}
	public List<WebElement> findElements (By element) {
		return driver.findElements(element);
		
	}

}
