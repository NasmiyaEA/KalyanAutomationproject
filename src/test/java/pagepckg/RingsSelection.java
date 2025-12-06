package pagepckg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RingsSelection {
	WebDriver driver;
public RingsSelection(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//*[@id=\"main_menu\"]/ul/li[7]/a")
WebElement jewellary;
@FindBy(xpath="//*[@id=\"main_menu\"]/ul/li[7]/div/ul/li/ul/li/div/div[1]/ul/li[10]/a")
WebElement rings;
public void ringSelection() throws IOException
{ 
	
	Actions act=new Actions(driver);
	act.moveToElement(jewellary).perform();	
	rings.click();
	File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(c, new File("C:\\Users\\nasmi\\Music\\Software Testing\\KalyanRing.png"));
	}
	
}

