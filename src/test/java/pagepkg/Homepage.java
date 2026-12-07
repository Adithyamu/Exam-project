package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"loop-container\"]/div/article/div[1]/h1")WebElement successmessage;
	@FindBy(xpath="//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")WebElement logoutbtn;
	
	public Homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String textmthd() {
		String Actualtext=successmessage.getText();
		return Actualtext;
	}
	
	public void logoutmthd()
	{
		logoutbtn.click();
	}

}
