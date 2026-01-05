package Utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersLogic implements ITestListener{
	public static WebDriver driver;
	
	Date d1= new Date();
   	
	   //System.out.println(d1.getTime());
	   	long EpochTime=d1.getTime();
	   //to covert this EPOCH time in to human understandable time we call parameterizex constructor of date class where we can pass epoch time as para
	   Date d2=new Date(EpochTime);
	 //  System.out.println(d2);
	//now we are taking required part from human understandable format by using substring method
	   String bforfinal=d2.toString();
	   String month= bforfinal.substring(4, 7);
	  String year= bforfinal.substring(24, 28);// 
	  
	  String date= bforfinal.substring(8, 10);
	  String hr= bforfinal.substring(11, 13);
	  String min= bforfinal.substring(14, 16);
	  String sec= bforfinal.substring(17, 19);
	 String dateFinal= date.concat(" ").concat(month).concat(" ").concat(year).concat(" ").concat(hr).concat(" ").concat(min).concat(" ").concat(sec);//concat chya jagi + pan waparu shakto as its string
	// System.out.println(dateFinal);
	
	

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		//WebDriver driver = BaseClass.driver; // reuse driver from BaseClass

		if(driver != null)
		{
			TakesScreenshot ts=(TakesScreenshot) driver;
			File source=ts.getScreenshotAs(OutputType.FILE);
			File destination=new File("C:\\Users\\Atul\\eclipse-workspace\\AmazonProject\\ScreenshotAmazonProject\\PassedTestCaseScreenshots" +dateFinal+ ".png");
			try {
				FileHandler.copy(source, destination);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		//WebDriver driver = BaseClass.driver; // reuse driver from BaseClass
		if(driver != null)
		{
			TakesScreenshot ts=(TakesScreenshot) driver;
			File source=ts.getScreenshotAs(OutputType.FILE);
			File destination=new File("C:\\Users\\Atul\\eclipse-workspace\\AmazonProject\\ScreenshotAmazonProject\\FailedTestCaseScreenshots\\TestCase" +dateFinal+ ".png");
			try {
				FileHandler.copy(source, destination);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
}
}
