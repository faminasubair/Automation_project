package pagepkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage 
{
	WebDriver driver;
	
	@FindBy(name="q")
	WebElement searchbtn;
	
	@FindBy(xpath="//*[@id=\"sticky-header\"]/div[2]/div/div[1]/div/nav/div[2]/ul/li[2]/a")
	WebElement dropdown;
	
	@FindBy(xpath="//*[@id=\"cart-icon-bubble\"]/i")
	WebElement carticon;
	
	@FindBy(xpath="//*[@id=\"sticky-header\"]/div[1]/div/div[4]/div[1]/div/a/i")
	WebElement wishlisticon;
	
	@FindBy(xpath="//*[@id=\"form-mini-cart\"]/div/div/div/button/span")
	WebElement cartexit;	
	
	public Homepage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this); 
	}
	
	public void searchmthd(String product)
	{
		searchbtn.click();
		searchbtn.sendKeys(product);
		searchbtn.sendKeys(Keys.ENTER);
	}
	
	public void dropdownmthd() 
	{
		dropdown.click();
	}
	
	public void wishlistmthd()
	{
		wishlisticon.click();
	}

	public void carticonmthd()
	{
		carticon.click();
		cartexit.click();
	}
	
	public String title() 
	{
		return driver.getTitle();
	}

}
