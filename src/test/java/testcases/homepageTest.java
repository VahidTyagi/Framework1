package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.baseclass;
import pages.Homepage;

public class homepageTest extends baseclass {
	
	
	Homepage homePage;
	@Test
	public void verifyHomePageTitle() {
		 homePage = new Homepage(driver);
		String expectedTitle = "Google";
	    String actualTitle = driver.getTitle();
	    Assert.assertEquals(actualTitle, expectedTitle, "Home page title does not match!");
	    System.out.println("This is homepageTest class");
	}
	
	@Test
	public void verifyGmailButtonClick() {
		 homePage = new Homepage(driver);
		homePage.clickGmailButton();
		String expectedTitle = "Gmail: Private and secure email at no cost | Google Workspace";
	    String actualTitle = driver.getTitle();
	    Assert.assertEquals(actualTitle, expectedTitle, "Gmail page title does not match!");
	}
	
	@Test
	public void verifyGmailButtonClick2() {
		 homePage = new Homepage(driver);
		homePage.clickGmailButton();
		String expectedTitle = "Gmail: Private and secure email at no cost | Google Workspace";
	    String actualTitle = driver.getTitle();
	    Assert.assertEquals(actualTitle, expectedTitle, "Gmail page title does not match!");
	}
	
	@Test
	public void verifyGmailButtonClick3() {
		 homePage = new Homepage(driver);
		homePage.clickGmailButton();
		String expectedTitle = "Gmail: Private and secure email at no cost | Google Workspace";
	    String actualTitle = driver.getTitle();
	    Assert.assertEquals(actualTitle, expectedTitle, "Gmail page title does not match!");
	}

}
