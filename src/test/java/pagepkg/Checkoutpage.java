package pagepkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class Checkoutpage 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"template--16813314605165__collection_list_JdY4ed\"]/div/div[2]/div/div/div[3]/div/div[1]/a/div/img")
	WebElement product;
	
	@FindBy(xpath="//*[@id=\"bls__product-grid\"]/div[1]/div/div[1]/a/div/div/img")
	WebElement selectproduct;
	
	@FindBy(xpath="//*[@id=\"product-form-template--16896240615533__main\"]/div[2]/div/div/shopify-accelerated-checkout/shopify-buy-it-now-button/button")
	WebElement buynow;
	
	@FindBy(id="email")
	WebElement emailfield;
	
	@FindBy(name="firstName")
	WebElement fname;
	
	@FindBy(name="lastName")
	WebElement lname;
	
	public Checkoutpage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this); 
	}
	
public void screenshotmthd() throws IOException
	
	{
	    File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(f, new File("C:\\Users\\mahin\\OneDrive\\Desktop\\Projectscrnshots\\beige.png"));
	}
	
	public void checkoutmthd()
	{
		product.click();
		selectproduct.click();
		buynow.click();
	}
	
	public void enterdetails(String email) 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(emailfield));
		emailfield.clear();
		emailfield.sendKeys(email);
		
		fname.sendKeys("Famina");
		Actions act=new Actions(driver);
		act.keyDown(fname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);       
		act.keyDown(fname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);      
		act.keyDown(lname,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);          
		act.perform();
	}
}
