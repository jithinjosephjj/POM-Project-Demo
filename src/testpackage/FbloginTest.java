package testpackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pagepackage.FbloginPage;

public class FbloginTest extends BaseclassFb {
	
	
	@Test
	public void testLogin()
	{
		FbloginPage ob=new FbloginPage(driver);
		ob.setValues("abc@gmail.com", "123");
		ob.login();
		
	}

}
