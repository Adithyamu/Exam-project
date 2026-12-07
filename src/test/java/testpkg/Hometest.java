package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Hometest extends Baseclass
{
	@Test(priority=1)
	public void testverification()
	{
		String successtxt=homeobj.textmthd();
		Assert.assertEquals(successtxt, "Logged In Successfully");
	}
	
	@Test(priority=2)
	public void logoutverify()
	{
		homeobj.logoutmthd();
	}

}
