package basepckge;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Baseclss {
	public static WebDriver driver;
//	ExtentSparkReporter reporter;
//	ExtentTest test;
//	ExtentReports extents;
//	@BeforeTest
//	public void extentReport()
//	{
//		extents=new ExtentReports();
//		reporter=new ExtentSparkReporter("./ReportsFolder/reportskalyan.png");
//		reporter.config().setDocumentTitle("Automation Report");
//		reporter.config().setReportName("Funtional Test");
//		reporter.config().setTheme(Theme.DARK);
//		extents=new ExtentReports();
//		extents.attachReporter(reporter);
//		extents.setSystemInfo("Host name", "local host");
//		extents.setSystemInfo("os", "Windows10");
//		extents.setSystemInfo("tester name", "Nasmiya");
//		extents.setSystemInfo("browser name", "chrome");
//		driver=new ChromeDriver();
//	}
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.kalyanjewellers.net/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	public void closeRandomPopupIfPresent() {
	    try {
	        WebElement closeBtn = driver.findElement(By.cssSelector(".popup_close"));
	        if (closeBtn.isDisplayed()) {
	            closeBtn.click();
	            System.out.println("Popup closed successfully.");
	        }
	    } catch (Exception e) {
	        // popup not present → ignore
	    }
	}


	
	@BeforeMethod
	public void alert() {
		closeRandomPopupIfPresent();
	}
//		 public void createTest() {
//		        test = extents.createTest("Test submission");
//		    }
	
	@AfterMethod
	public void popupClose()
	{
		closeRandomPopupIfPresent();
	}
//	public void browserClose(ITestResult result)
//	{
//		if(result.getStatus()==ITestResult.FAILURE)
//		{
//			test.log(Status.FAIL, "test case failed is"+result.getName());
//			test.log(Status.FAIL, "test case failed is"+result.getThrowable());
//			
//		}
//		else if(result.getStatus()==ITestResult.SKIP)
//		{
//			test.log(Status.SKIP, "test case skipped is"+result.getName()); 
//		}
//		else if(result.getStatus()==ITestResult.SUCCESS)
//		{
//			test.log(Status.PASS, "test case passed is "+result.getName());
//		}
//	}
	
	

//	 @AfterTest
//	    public void endReport() {
//	        extents.flush();
//	    }

}
