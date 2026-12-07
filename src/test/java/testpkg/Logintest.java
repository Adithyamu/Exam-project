package testpkg;


import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Logintest extends Baseclass
{
	@Test(priority=1)
	public void loginverification()
	{
	     loginobj.loginmthd("student", "Password123");
	}
	
	
	@Test(priority=2)
	public void urlvalidation()
	{
		String Homeurl=loginobj.urlmthd();
		System.out.println(Homeurl);
		Assert.assertEquals(Homeurl, "https://practicetestautomation.com/logged-in-successfully/");
	}
		

}
