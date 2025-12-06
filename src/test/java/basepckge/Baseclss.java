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
	
	@AfterMethod
	public void popupClose()
	{
		closeRandomPopupIfPresent();
	}

	

	 @AfterTest
	    public void tearDown {
	        driver.close();
	    }

}
