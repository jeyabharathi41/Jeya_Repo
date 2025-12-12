package objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class leftNavigationPage {
	 WebDriver driver;
	 
	 public leftNavigationPage(WebDriver driver) {
	        this.driver = driver;
	        // Initialize PageFactory elements
	        PageFactory.initElements(driver, this);
	    }

	 @FindBy(xpath = "//span//h6")
	 public WebElement selectedoption;
	 
	 @FindBy(xpath = "(//a//following-sibling::span)[6]")
	 public WebElement myInfoOption;
}
