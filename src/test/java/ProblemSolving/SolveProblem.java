package ProblemSolving;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Date;
import java.sql.DriverManager;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;

import automation.SeleniumProject.commonTests.BaseTest;

public class SolveProblem extends BaseTest {

	// create a list for storing the links ,loop for every link to verify the link
	// status code is 200 using HttpURLConnection
	@Test (enabled = false)
	public void VerifyAllLinks() throws MalformedURLException, IOException {
		int statusCode;
		
		driver.get("https:google.com");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		for (WebElement link : links) {
			String linkHref = link.getAttribute("href");
			try {
			HttpURLConnection connection = (HttpURLConnection) new URL(linkHref).openConnection();
			connection.setRequestMethod("HEAD");
			connection.connect();			
			statusCode = connection.getResponseCode();
			if (statusCode == 200) {
				System.out.println(link.getText() + ": Valid Response code received:" + statusCode);				
			} else {
				System.out.println(link.getText() + ": Broken response code received:" + statusCode);
			}
		} catch (Exception e) {
			System.out.println(link.getText() + ": Exception occured for this link");
		}

			System.out.println(link.getAttribute("href"));
		}

	}
	
	// Select a value from the first dropdown , Wait until the second dropdown is populated ,Select a value from the second dropdown.
	@Test (enabled = false)	
	public void dependentDropDownSelection() {
		driver.get("https://demoqa.com/automation-practice-form");
		WebElement stateDropdownElement = driver.findElement(By.id("state"));
		WebElement countryDropdownElement = driver.findElement(By.id("country"));
		
		Select selectCountryDropdown = new Select(countryDropdownElement);
		Select stateDropDown = new Select(stateDropdownElement);
		
		selectCountryDropdown.selectByVisibleText("India");		
		// wait until the second dropdown is populated
		FluentWait<WebDriver> wait =  new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(15))      // total wait time
                .pollingEvery(Duration.ofSeconds(1))       // check every second
                .ignoring(NoSuchElementException.class);  		
		
		// Step 2: Define FluentWait with Lambda
        wait.until(d ->stateDropdownElement.isDisplayed() && stateDropDown.getOptions().size() >= 1);

        // Step 4: Select State        
        stateDropDown.selectByVisibleText("Tamil Nadu");
	}
	@Test (enabled = false)
	public void dynamicTableDataToHashmap() {
		List<Map<String, String>> tableData;
		WebElement table = driver.findElement(By.id("tableId"));		
		List<WebElement> headers = table.findElements(By.tagName("th"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));       
		List<Map<String, String>> data = new ArrayList<>();

		for (WebElement row : rows.subList(1, rows.size())) {
		    List<WebElement> cells = row.findElements(By.tagName("td"));
		    Map<String, String> rowData = new LinkedHashMap<>();
		    for (int i = 0; i < headers.size(); i++) {
		        rowData.put(headers.get(i).getText(), cells.get(i).getText());
		    }
		    data.add(rowData);
		}

	}
	
	
	//capture dropdown element,create select obj, perform selection
	public void dropdownSelectWithPartialText(String partialText , WebElement dropdownElement) {
		Wait<WebDriver> wait = new FluentWait(driver).withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
		
		Select dropdown = new Select(dropdownElement);
		wait.until(d ->dropdownElement.isDisplayed() && dropdown.getOptions().size() >= 1);	
		dropdown.selectByContainsVisibleText(partialText);
		
		
	}
	
	@Test (enabled = false)
	public void iframePractice() {
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		WebElement frameElement = driver.findElement(By.name("SingleFrame"));
		driver.switchTo().frame(frameElement);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Test");
	}
	
	@Test (enabled = false)
	public void streamPractice() throws IOException {
		FileInputStream fs = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\Resources\\Config.properties");

        byte[] data = fs.readAllBytes();
        String fileContent = new String(data);
        System.out.println("stream: " + fileContent);
        
        FileReader fr = new FileReader(System.getProperty("user.dir") + "\\src\\Resources\\Config.properties");
        System.out.println("Reader: " + (char) fr.read());
        
	}
	@Test (enabled = true)
	public void calendarDateSelection() {
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		String targetDate = "13-Sep-2027";
		LocalDate formattedDate = LocalDate.parse(targetDate, DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
		// Extract day, month, and year from the formatted date
		int targetYear = formattedDate.getYear();
		String targetMonth = String.valueOf(formattedDate.getMonth());
		int targetDay = formattedDate.getDayOfMonth();
		
		LocalDate.now().plusDays(30);
		
		WebElement calenderElement = driver.findElement(By.xpath("//input[@id='datepicker1']/following::img[@src='http://jqueryui.com/resources/demos/datepicker/images/calendar.gif']"));
		WebElement monthEement = driver.findElement(By.className("span.ui-datepicker-month"));
        WebElement yearElement = driver.findElement(By.className("span.ui-datepicker-year"));
        WebElement monthNextButton = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
        WebElement monthPrevButton = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']"));
        WebElement yearNextButton = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
        WebElement yearPrevButton = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']"));
        
       // Open the calendar widget    		
		calenderElement.click();
		if (Integer.parseInt(yearElement.getText()) < targetYear) {
			while (Integer.parseInt(yearElement.getText()) < targetYear) {
				yearNextButton.click();
			}
		} else if (Integer.parseInt(yearElement.getText()) > targetYear) {
			while (Integer.parseInt(yearElement.getText()) > targetYear) {
				yearPrevButton.click();
			}
		}
		
		while(true) {
			if(monthEement.getText().equalsIgnoreCase(targetMonth)){break;}
		if (Month.valueOf(monthEement.getText().toUpperCase()).getValue() > Month.valueOf(targetMonth.toUpperCase()).getValue()) {
            monthNextButton.click();
        } else if (Month.valueOf(monthEement.getText().toUpperCase()).getValue() < Month.valueOf(targetMonth.toUpperCase()).getValue()) {
            monthPrevButton.click();
		}
	}
	driver.findElement(By.xpath("//a[text()='" + targetDay + "']")).click();
	

	}
	
}