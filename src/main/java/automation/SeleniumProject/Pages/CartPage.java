package automation.SeleniumProject.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class CartPage {
	private WebDriver driver;
	private WebElement cartPage;
	private WebElement removeButton;
	private WebElement productFromCart;

	public CartPage(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getCartPageElement() {
		cartPage = driver.findElement(By.xpath("//div[@class='cart']"));
		return cartPage;
	}

	public List<WebElement> getCartProducts() {
		List<WebElement> cartProducts = driver.findElements(By.xpath("//div[@class='cart']//div[@class='infoWrap']"));
		return cartProducts;
	}

	public WebElement getProductRemoveButton() {
		removeButton = productFromCart.findElement(By.xpath("//button[@class='btn btn-danger']"));
		return removeButton;
	}

	// Action methods

	public WebElement getProductFromCartByName(String productName) {
		productFromCart = getCartProducts().stream()
				.filter(p -> p.findElement(By.tagName("h3")).getText().equalsIgnoreCase(productName)).findFirst()
				.orElse(null);
		return productFromCart;
	}

	public void removeProductFromCartByName(String productName) {
		 WebElement product = getProductFromCartByName(productName);
		    Assert.assertNotNull(product, "❌ Product '" + productName + "' not found in cart!");

		    // Locate the remove button relative to the product element
		    getProductRemoveButton().click();
		    System.out.println("✅ Removed product '" + productName + "' from cart.");
	}

	public void waitForCartPageToLoad() {
		cartPage = driver.findElement(By.xpath("//div[@class='cart']"));
	}

	public boolean isProductPresentInCart(String productName) {
		try {
			getProductFromCartByName(productName);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}

	}

	public boolean isProductRemovedFromCart(String productToBuy) {
		// check if product is removed from cart

		if (!isProductPresentInCart(productToBuy))
			return true;
		else
			return false;
	}
}
