package automation.SeleniumProject.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import automation.SeleniumProject.Pages.*;
import automation.SeleniumProject.commonTests.BaseTest;

public class ErrorValidationTest extends BaseTest{
	private String invalidCredentialMsg;

	@Test(groups= {"Regression"})
	public void ValidateInvalidCredentials() throws InterruptedException {
		String email = "testuser@testmail.com";
		String password = "xyz";
		
		getPageObjectManager().getLoginPage().loginToApplication(email, password);
		CommonPage.WaitforElementVisible(getPageObjectManager().getLoginPage().getInvalidCredentialMsgElement());
		Assert.assertEquals("Incorrect email or password.",getPageObjectManager().getLoginPage().getInvalidCredentialMsgElement().getText() , "Invalid credentials message is not displayed");
		Thread.sleep(2000);
		
	}
}