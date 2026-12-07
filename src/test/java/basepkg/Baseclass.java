package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Homepage;
import pagepkg.Loginpage;

public class Baseclass 
{
	public static WebDriver driver;
	public Loginpage loginobj;
	public Homepage homeobj;
	
	@BeforeTest
	public void browsersetup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void objectmthd()
	{
		loginobj=new Loginpage(driver);
		homeobj=new Homepage(driver);
	}

}
