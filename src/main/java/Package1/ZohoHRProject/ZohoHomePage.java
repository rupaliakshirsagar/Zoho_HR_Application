package Package1.ZohoHRProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ZohoHomePage {
	WebDriver driver;
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(xpath="//a[text()='Sign In'][1]")
	private WebElement startTosigninButton;
	
	//emailId text box
	@FindBy(xpath="//input[@id='login_id']")
	private WebElement emailIdOrCustId;
	
	//NextButton
	@FindBy(xpath="//button[@id='nextbtn']")
	private WebElement NextBtn;
	//enter password
	@FindBy(xpath="//input[@id='password']")
	private WebElement passwordfield;
	
	//click on signin
	@FindBy(xpath="(//span[text()='Sign in'])[2]")
	private WebElement signinbtn;
	
	
	
	
	
	
	public void clickOnSignInButtonZoho() throws InterruptedException
	{
		startTosigninButton.click();
		Thread.sleep(1000);
		
	}
	
	public void enterCustOrEmailID(String userID)
	{
		emailIdOrCustId.sendKeys(userID);
	}
	
	public void clickNextButton()
	{
		NextBtn.click();
	}
	
	public void enterPassword(String password)
	{
		//password.sendKeys("Zoho@20590");//valid
		
		passwordfield.sendKeys(password);
		
	}
	
	public void clickOnSignIn()
	{
		signinbtn.click();
		//locator to verify rupali nerkar profile name present on page or not (//div[@class='user-info userinfoClass']/p)[1]
	}
	
	public ZohoHomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	
	

}
