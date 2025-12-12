package objects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logoutPage {
	
	WebDriver driver;
	 
	 public logoutPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	 @FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	 public WebElement userProfileOptions;
	 
	 @FindBy(xpath = "(//a[@class='oxd-userdropdown-link'] )[4]")
	 public WebElement btnLogOut;
	 
	 
	 
	

}
