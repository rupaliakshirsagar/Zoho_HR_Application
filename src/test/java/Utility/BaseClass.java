package Utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass extends ListenersLogic {

    public static WebDriver driver;
    public static WebDriverWait wait;   // Explicit wait object

    @Parameters("browser")
    @BeforeMethod
    public void launch(String nameOfBrowser) {

        System.out.println("DEBUG: Amazon BaseClass::launch ");

        if (nameOfBrowser.equalsIgnoreCase("chrome")) {
            System.out.println("DEBUG: ZohoHR BaseClass::chrome ");
            ChromeOptions options = new ChromeOptions();
            options.addArguments("start-maximized");   // maximize via ChromeOptions
            options.addArguments("--disable-notifications"); // optional: block popups
            driver = new ChromeDriver(options);
        } 
        else if (nameOfBrowser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            driver.manage().window().maximize();
        } 
        else if (nameOfBrowser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        }

        driver.get("https://www.zoho.com/people/");
        driver.navigate().refresh();
        System.out.println("DEBUG: BaseClass executed");

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("DEBUG: ZohoHR BaseClass::ImplicitWait set for 10 sec ");

        // Explicit wait (global object you can reuse in tests)
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("DEBUG: ZohoHR BaseClass::ExplicitWait set for 15 sec ");
    }

    @AfterMethod
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }
}