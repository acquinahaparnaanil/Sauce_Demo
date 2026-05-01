package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.CARTPAGE;
import page.CHECKOUTPAGE;
import page.HOMEPAGE;
import page.LOGINPAGE;
import utility.ConfigReader;

public class SAUCEDEMOBASECLASS {

	 public static WebDriver driver;
	    public CHECKOUTPAGE CHECKOUT;
	    public CARTPAGE CART;
	    public HOMEPAGE HOME;
	    public LOGINPAGE LOGIN;
	    
	    
	public static ExtentSparkReporter reporter;
    public static ExtentTest test;
    public static ExtentReports extent;
    
	 @BeforeTest
	    public void setUp() {
	    	
	    	reporter = new ExtentSparkReporter("./Reports/myreport1.html");
	    	reporter.config().setDocumentTitle("Automationreport");
	    	reporter.config().setReportName("functional test");
	    	reporter.config().setTheme(Theme.DARK);
	    	extent = new ExtentReports();
	    	extent.attachReporter(reporter);
	    	extent.setSystemInfo("hostname", "localhost");
	    	extent.setSystemInfo("os", "windows10");
	    	extent.setSystemInfo("testername", "Acquinah");
	    	extent.setSystemInfo("Browser Name", "chrome");
	    	
	    	ChromeOptions options = new ChromeOptions();
	        options.addArguments("--incognito"); // for incognito
	        driver = new ChromeDriver(options);
	        
	        driver.get(ConfigReader.getProperty("url"));
	        
	    	//driver = new ChromeDriver();
	        
	        driver.get("https://www.saucedemo.com/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    }
	 
	 @BeforeMethod
	    public void method() 
	    {
		    LOGIN = new LOGINPAGE(driver);
            HOME = new HOMEPAGE(driver);
	        CART = new CARTPAGE(driver);
	        CHECKOUT = new CHECKOUTPAGE(driver);
	    }
	    
	    @AfterTest
	    public void teardown()
	    {
	        extent.flush();
	        driver.quit();
	    }

	    @AfterMethod
	    public void browserclose(ITestResult result) throws IOException
	    {
	        if(result.getStatus()==ITestResult.FAILURE)
	        {
	            test.log(Status.FAIL, "test case failed is"+result.getName());
	            test.log(Status.FAIL, "test case failed is"+result.getThrowable());
	        }
	        else if(result.getStatus()==ITestResult.SKIP)
	        {
	            test.log(Status.SKIP, "test case skipped is"+result.getName());
	        }
	        else if(result.getStatus()==ITestResult.SUCCESS)
	        {
	            test.log(Status.PASS, "test case Passed is"+result.getName());
	        }
	    }
}
