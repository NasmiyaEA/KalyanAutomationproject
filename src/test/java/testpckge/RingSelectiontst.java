package testpckge;

import java.io.IOException;

import org.testng.annotations.Test;

import basepckge.Baseclss;
import pagepckg.RingsSelection;

public class RingSelectiontst extends Baseclss {
@Test
public void selectRing() throws IOException
{
	try {
	RingsSelection ob=new RingsSelection(driver);
	ob.ringSelection();
	
	}
	catch(Exception e)
	{
		closeRandomPopupIfPresent();
		 System.out.println("Popup handled or other exception occurred: " + e.getMessage());
		
	}
	
}
}
