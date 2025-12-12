package objects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;


public class loginPage {
	WebDriver driver;
	 public loginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	 @FindBy(xpath = "//input[@placeholder='Username']")
	 public WebElement txtusername;
	 
	 @FindBy(css = "input[placeholder='Password']")
	 public WebElement txtpassword;
	 
	 @FindBy(css = "button[type='submit']")
	 public WebElement btnLogin;
	 
	
	}
		


