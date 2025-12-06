package pagepckg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;

import basepckge.Baseclss;

public class FeedbackSubmissionPg {
	WebDriver driver;
	JavascriptExecutor js;
	public FeedbackSubmissionPg(WebDriver driver)
	{
		this.driver=driver;
		this.js=(JavascriptExecutor) driver;
		PageFactory.initElements(new AjaxElementLocatorFactory(driver, 20),this);
	}
	@FindBy(name="fdb_name")
	WebElement fullname;
	@FindBy(name="fdb_mobile")
	WebElement mobilenum;
	@FindBy(name="fdb_email")
	WebElement email;
	@FindBy(xpath="//*[@id=\"fdb_form\"]/div[4]/select")
	WebElement feedBackType;
	@FindBy(id="fdb-form-btn")
	WebElement submitBtn;
	@FindBy(id="fdb_full")
	WebElement feedBack;
	@FindBy(xpath="//*[@id=\"feedbackForm\"]/button")
	WebElement submitBtn2;
	public void scrolling()
	
	{
		js.executeScript("window.scrollBy(0,500)","");
	}
	
	public void formFilling1(String fullName,String mobileNum,String Email)
	{  
		scrolling();
		fullname.sendKeys(fullName);
		mobilenum.sendKeys(mobileNum);
	    email.sendKeys(Email);
	    Select fdbk=new Select(feedBackType);
	    fdbk.selectByValue("Store Related Complaints");
	    submitBtn.click();
	   
	    
	}
	public void FormFilling2(String Feedback)
	{
		feedBack.sendKeys(Feedback);
		submitBtn2.click();
		
	}
	

	

}

