package automation.SeleniumProject.Pages;

import org.openqa.selenium.WebDriver;

import automation.SeleniumProject.CommonUtils.FileProcessUtils;

public class PageObjectManager {
	public WebDriver driver;
	
	public PageObjectManager(WebDriver driver){
		this.driver = driver;
	}
	
	public LoginPage getLoginPage() {
		LoginPage login = new LoginPage(driver);
		return login;
	}

	public HomePage getHomePage() {
		HomePage home = new HomePage(driver);
		return home;
	}

	public CartPage getCartPage() {
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	

}
