package automation.SeleniumProject.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import automation.SeleniumProject.CommonUtils.LoggerManager;

public class LoginPage {
	 private WebDriver driver;	
	 
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// getter and setter usage example
	public  WebElement getEmailField() {
		WebElement emailField = driver.findElement(By.xpath("//input[@id='userEmail']"));
		return emailField;
	}


	// page factory usage example
	@FindBy(xpath = "//input[@id='userPassword']")
	private WebElement passwordField;
	@FindBy(xpath = "//input[@id='login']")
	private WebElement loginButton;	

	
	public void setEmail(String email) {
		getEmailField().clear();
		getEmailField().sendKeys(email);
	}

	public void setPassword(String password) {
		passwordField.sendKeys(password);
	}

	public void clickLogin() {
		loginButton.click();
	}
	public void getURL(String url) {
		driver.get(url);
	}
	public WebElement getLandingPage() {
		WebElement landingPage = driver.findElement(By.xpath("//section[@id='products']"));
		return landingPage;
	}
	public WebElement getInvalidCredentialMsgElement() {
		WebElement invalidCredentialMsgElement = driver.findElement(By.xpath("//div[contains(@class,'flyInOut')]"));
		return invalidCredentialMsgElement;
		
	}

	
//Methods
	public void loginToApplication( String email, String password) throws InterruptedException {			
		setEmail(email);
		setPassword(password);
		clickLogin();
		LoggerManager.pass("🔐 Logged in with user: " + email);
		

	}
	
	public void launchApplication(String url) {
		driver.get(url);
		LoggerManager.pass("🌐 Navigated to URL: " + url);
	}

	public void waitForLoginPageToLoad() {
		CommonPage.WaitforElementVisible(getEmailField());
		
	}
	
}
