package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CreatePage {

WebDriver driver;
	
	@FindBy(xpath ="//*[@id=\"reg_pages_msg\"]/a")	
	WebElement createpagelink;
	

}
