package automation.SeleniumProject.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.apache.logging.log4j.Logger;
import automation.SeleniumProject.CommonUtils.*;

public class HomePage {

	private WebDriver driver;

	private WebElement homePage;
	private List<WebElement> allProducts;
	private WebElement homeButton;
	private WebElement cartButton;
	private WebElement orderButton;
	private WebElement productAddedToCartMsgElement;
	private WebElement addToCartButton;
	private WebElement signoutButtonElement;

	// constructor
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	// getters
	public List<WebElement> getAllProducts() {
		allProducts = driver.findElements(By.xpath("//div[@class='card-body']"));
		return allProducts;
	}

	public WebElement getCartButton() {
		cartButton = driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]"));
		return cartButton;
	}

	public WebElement getOrdertButton() {
		orderButton = driver.findElement(By.xpath("//button[contains(@routerlink,'myorders')]"));
		return orderButton;
	}

	public WebElement getProductAddedToCartMsgElement() {
		productAddedToCartMsgElement = driver.findElement(By.xpath("//div[@class='ng-tns-c4-6 toast-message ng-star-inserted']"));
		return productAddedToCartMsgElement;
	}

	public WebElement getHomePageElement() {
		homePage = driver.findElement(By.xpath("//section[@id='products']"));
		return homePage;
	}

	public WebElement getAddToCartButton(WebElement productElement) {
		addToCartButton = productElement.findElement(By.xpath(".//button[@class='btn w-10 rounded']"));
		return addToCartButton;
	}
	
	public WebElement getSignoutButtonElement() {
		signoutButtonElement = driver.findElement(By.xpath("//ul /li/button[text()=' Sign Out ']"));
		return signoutButtonElement;
	}
	
	

	// setters

	// methods
	public void addToCartByName(String productName) throws InterruptedException {
		Thread.sleep(5000);
		while (!getHomePageElement().isDisplayed()) {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		LoggerManager.pass("HomePage loaded successfully.");
		try {
			WebElement product = getAllProducts().stream()
					.filter(p -> p.findElement(By.tagName("b")).getText().equalsIgnoreCase(productName)).findFirst()
					.orElse(null);
			if (product == null) {
				LoggerManager.fail("Product" + productName + "not found!");
				return;
			}
			LoggerManager.pass("Product found: " + productName);
			Thread.sleep(2000);
			CommonPage.WaitforElementClick(getAddToCartButton(product));
			Thread.sleep(2000);
			getAddToCartButton(product).click();			
			LoggerManager.pass("Product Added to Cart: " + productName );
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to add product to cart: " + e.getMessage());
		}
	}
	
	public void getCartValue() {
		String cartValue = getCartButton().getText();
		LoggerManager.pass("Cart Value : " + cartValue);
	}

//	public void waitForHomePageToLoad() {
//		homePage = driver.findElement(By.xpath("//section[@id='products']"));
//		while (!homePage.isDisplayed()) {
//			try {
//				Thread.sleep(100);
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//		}
//		LoggerManager.info("HomePage loaded successfully.");
//	}
}
