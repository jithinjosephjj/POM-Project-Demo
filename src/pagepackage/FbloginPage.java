package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbloginPage {
	
	WebDriver driver;
	
	@FindBy(id="email")
	WebElement username;
	
	@FindBy(id="pass")
	WebElement password;
	
	@FindBy(name="login")
	WebElement fbloginbutton;
	
	public FbloginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public void setValues(String email,String pass)
	{
		username.sendKeys(email);
		password.sendKeys(pass);
			
	}
	public void login()
	{
		fbloginbutton.click();
		
	}
	
	

}
