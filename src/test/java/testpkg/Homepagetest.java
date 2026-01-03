package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Homepage;

public class Homepagetest extends Baseclass
{
	
	@Test(priority=1)
	public void searchtest()
	{
		Homepage homeobj=new Homepage(driver);
		homeobj.searchmthd("Rings");
		homeobj.dropdownmthd();
		homeobj.wishlistmthd();
		homeobj.carticonmthd();
	}
	
	@Test(priority=2)
	public void titlevaldtn()
	{
		Homepage homeobj=new Homepage(driver);
		String exp_title="Thebeige.in - One stop store for lifestyle accessories";
		
		String act_title=driver.getTitle();
		
		System.out.println(act_title);
		
		if(exp_title.equals(act_title))
		{
			System.out.println("Title is Thebeige.in - One stop store for lifestyle accessories");
		}
		else
		{
			System.out.println("Title not matching");
		}
	}
}
