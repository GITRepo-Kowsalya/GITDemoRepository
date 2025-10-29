package automation.SeleniumProject.Tests;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.sql.DriverManager;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import automation.SeleniumProject.CommonUtils.*;
import automation.SeleniumProject.Pages.CommonPage;
import automation.SeleniumProject.commonTests.BaseTest;


public class ProductCatalogTest extends BaseTest {

	@Test(dataProvider = "TestDataForCredentalsAndProducts", groups = { "Regression", "Sanity" })
	public void AddSingleProductToCart(HashMap<String, String> data) throws InterruptedException {
		// login to application
		getPageObjectManager().getLoginPage().loginToApplication(data.get("emailId"), data.get("password"));
		getPageObjectManager().getHomePage().addToCartByName(data.get("productToBuy"));
//		CommonPage.WaitforElementVisible(getPageObjectManager().getHomePage().getProductAddedToCartMsgElement());
//		Assert.assertEquals(getPageObjectManager().getHomePage().getProductAddedToCartMsgElement().getText(),
//				"Product Added To Cart", "Product added to cart message is not displayed");
//		
//		
		

	}

	@Test(enabled=false,dataProvider = "TestDataForCredentalsAndProducts", groups = { "Regression" })
	public void removeProductFromCart(HashMap<String, String> data) throws Exception {
		getPageObjectManager().getLoginPage().loginToApplication(data.get("emailId"), data.get("password"));		
		getPageObjectManager().getHomePage().getCartButton().click();
		Thread.sleep(2000);
		getPageObjectManager().getCartPage().waitForCartPageToLoad();
		getPageObjectManager().getCartPage().getProductFromCartByName(data.get("productToBuy"));
		getPageObjectManager().getCartPage().removeProductFromCartByName(data.get("productToBuy"));

	}

	@DataProvider(name = "TestDataForCredentalsAndProducts")   
	
	public Iterator<Object[]>  getData() throws IOException   {
		//A TestNG DataProvider must return one of the following types:Object[][] → classic 2D array or Iterator<Object[]> → an iterator over Object array or Object[][] wrapped in List<Object[]> → a list of Object arrays.
		// read json to string
		List<HashMap<String, String>> dataEntries = FileProcessUtils.getJsonToMap(System.getProperty("user.dir") + "\\testData\\TestDataForCredentalsAndProducts.json");
		// convert List to Object Array
		List<Object[]> dataObjects = new ArrayList<Object[]>();
		for (HashMap<String, String> entry : dataEntries) {
			dataObjects.add(new Object[] {entry});
		}		
		return dataObjects.iterator();
		
		// Using HashMap to send multiple data
//		HashMap<String, String> data1 = new HashMap<String, String>();
//		data1.put(EMAIL_KEY, "testuser@testmail.com");
//		data1.put(PASSWORD_KEY, "Password@01");
//		data1.put("productToBuy", "ZARA COAT 3");
//
//		HashMap<String, String> data2 = new HashMap<String, String>();
//		data2.put(EMAIL_KEY, "dummyuserTest@test.com");
//		data2.put(PASSWORD_KEY, "Password@02");
//		data2.put("productToBuy", "ADIDAS ORIGINAL");
//		return new Object[][] { { data1 }, { data2 } };
		

		// return new Object[][] { { "testuser@testmail.com","Password@01","ZARA COAT 3"
		// } }; -->direct method to send

	}
	

}
