package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Cartpage;

public class Cartpagetest extends Baseclass
{
	@Test
	public void productmthdtest()
	{
		Cartpage cartobj=new Cartpage(driver);
		cartobj.productmthd();
	}

}
