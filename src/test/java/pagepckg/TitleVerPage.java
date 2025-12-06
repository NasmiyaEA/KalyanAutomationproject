package pagepckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class TitleVerPage {
	WebDriver driver;
	public TitleVerPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
public void TitleVer()
{
	String expTitle="Kalyan Jewellers | Buy Online Gold, Diamonds & Necklace Jewellery";
	String actTitle=driver.getTitle();
	Assert.assertEquals(actTitle, expTitle,"Title is different");
	
}

}
