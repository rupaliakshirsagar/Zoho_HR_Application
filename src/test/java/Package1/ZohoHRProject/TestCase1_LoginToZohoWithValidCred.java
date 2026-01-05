package Package1.ZohoHRProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.TestData;

public class TestCase1_LoginToZohoWithValidCred extends BaseClass{
	
	@Test(dataProvider = "dataProviderCode", dataProviderClass = TestData.class)
	public void loginZohoValidCredentials(String userId,String password) throws InterruptedException
	{
		
		ZohoHomePage zohohomepage=new ZohoHomePage(driver);
		zohohomepage.clickOnSignInButtonZoho();
		zohohomepage.enterCustOrEmailID(userId);
		zohohomepage.clickNextButton();
		zohohomepage.enterPassword(password);
		zohohomepage.clickOnSignIn();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(2000));
		WebElement userName=wait.until(ExpectedConditions.visibilityOfElementLocated(
			    //By.xpath("(//div[@class='user-info userinfoClass']/p)[1]")));
				
				By.xpath("//div[@class='zpl_ellipsis']")));
		
		//Assertion
		Assert.assertTrue(userName.isDisplayed(),"UserName is not present after login");
		
		
		
		
	}
	
	

}
