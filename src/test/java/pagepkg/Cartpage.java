package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"template--16813314605165__collection_list_JdY4ed\"]/div/div[2]/div/div/div[1]/div/div[1]/a/div/img")
	WebElement necklaceoptn;

	@FindBy(xpath="//*[@id=\"bls__product-grid\"]/div[10]/div/div[1]/a/div/div/img")
	WebElement productclick;
	
	@FindBy(xpath="//*[@id=\"product-form-template--16896240615533__main\"]/div[1]/div[2]/button[1]")
	WebElement addtocart;
	
	@FindBy(xpath="//*[@id=\"cart-icon-bubble\"]/i")
	WebElement carticon;

	public Cartpage(WebDriver driver2) 
	{
		this.driver=driver;
		PageFactory.initElements(driver2, this);	
	}

	public void productmthd()
	{
		necklaceoptn.click();
		productclick.click();
		addtocart.click();
		carticon.click();	
	}
}
