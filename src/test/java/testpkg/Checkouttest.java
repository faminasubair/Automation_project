package testpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Checkoutpage;

public class Checkouttest extends Baseclass
{	
	@Test
	public void emailentertest() throws IOException
	{
		Checkoutpage checkobj=new Checkoutpage(driver);
		checkobj.screenshotmthd();
		checkobj.checkoutmthd();
		checkobj.enterdetails("fmna8603@gmail.com");
	}
	
}
