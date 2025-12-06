package testpckge;

import org.testng.annotations.Test;

import basepckge.Baseclss;
import pagepckg.TitleVerPage;

public class TiltlVerTest extends Baseclss{
	@Test
	public void testRun()
	{
		TitleVerPage title=new TitleVerPage(driver);
		title.TitleVer();
	}

}
