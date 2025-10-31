package automation.SeleniumProject.Tests;

import org.testng.annotations.Test;

import automation.SeleniumProject.commonTests.*;

public class DummyTest extends BaseTest {
	
	@Test
	public void simplePrint() {
		System.out.println("This is a dummy test simple print message");
	}
	
	public void anotherMethod() {
        System.out.println("This is another method in DummyTest class");
    }

	public void thirdMethod() {
		System.out.println("This is yet another method in DummyTest class");
	}

	public void fourthMethod() {
		System.out.println("This is the fourth method in DummyTest class");
	}
	
	
	

}
