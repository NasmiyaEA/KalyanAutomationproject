package testpckge;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import basepckge.Baseclss;
import pagepckg.FeedbackSubmissionPg;
import utitlitiespckge.Form1;


public class Feedbacksubmissiontst extends Baseclss{
	@FindBy(id="fdb_full")
	WebElement feedBack;
	@Test
	public void formSubmitTest()
	{
   
	FeedbackSubmissionPg ob=new  FeedbackSubmissionPg(driver);

	//FeedbackSubmissionfield2 ob2=new FeedbackSubmissionfield2(driver);
	
	String x1="C:\\Users\\nasmi\\Music\\Software Testing\\Projects\\kalyanForm1.xlsx";
	String Sheet="Sheet1";
	int rowCount=Form1.getRowCount(x1, Sheet);
	
	for(int i=1;i<=rowCount;i++)
	{
		try {
		String fullName=Form1.getCellValue(x1, Sheet, i, 0);
        System.out.println("FullName---"+fullName);
     String mobNum=Form1.getCellValue(x1, Sheet, i, 1);
      System.out.println("MobileNumber---"+mobNum);
      String eMail=Form1.getCellValue(x1, Sheet, i, 2);
      System.out.println("email is---"+eMail);
      
     //Passing name,mobnum,email as parameters and clicking submit buttton
      
     ob.formFilling1(fullName,mobNum,eMail);
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
     ob.FormFilling2("Not Good");
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
     ob.scrolling();
     driver.navigate().refresh();
		}
		catch (Exception e) {
            System.out.println("Popup or other error occurred on row " + i);
            closeRandomPopupIfPresent();
            ob.scrolling();
            driver.navigate().refresh();
            continue;
        }
    
		
		

}
} 
}

