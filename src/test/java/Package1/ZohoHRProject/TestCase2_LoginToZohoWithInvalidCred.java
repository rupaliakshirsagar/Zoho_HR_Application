package Package1.ZohoHRProject;

import java.time.Duration;
import java.util.concurrent.ExecutionException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.TestData;

public class TestCase2_LoginToZohoWithInvalidCred extends BaseClass
{
@Test(dataProvider="dataProviderCode",dataProviderClass=TestData.class)
	public void loginZohoWithInvalidCredMethod(String userID,String password) throws InterruptedException
	{
		ZohoHomePage zohohomepage=new ZohoHomePage(driver);
		zohohomepage.clickOnSignInButtonZoho();
		zohohomepage.enterCustOrEmailID(userID);
		zohohomepage.clickNextButton();
		zohohomepage.enterPassword(password);
		zohohomepage.clickOnSignIn();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[@class='fielderror errorlabel' and text()='Incorrect password. Please try again.']")));
	
		// Assertion
		Assert.assertTrue(errorMsg.isDisplayed(), "Error message for invalid credentials is not displayed!");
	}
}
