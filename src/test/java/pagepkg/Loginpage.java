package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"username\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"submit\"]")WebElement submitbtn;
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void loginmthd(String un,String pwd)
	{
		username.sendKeys(un);
		password.sendKeys(pwd);
		submitbtn.click();
	}
	
	public String urlmthd()
	{
		String Actualurl=driver.getCurrentUrl();
		return Actualurl;
	}

}
