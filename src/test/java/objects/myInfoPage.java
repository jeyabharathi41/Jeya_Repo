package objects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class myInfoPage {
	 
	 WebDriver driver;
		 
		public myInfoPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	 @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--text']")
	 public WebElement btnAddFile;
	 
	 @FindBy(css = ".oxd-file-button")
	 public WebElement btnBrowse;
	 
	
	 @FindBy(xpath = "//input[@type='file']")
	 public WebElement btnInputFile;
	 
	 @FindBy(css = "textarea[placeholder='Type comment here']")
	 public WebElement txtComment;
	 
	 @FindBy(xpath = "(//button[@type='submit'])[3]")
	 public WebElement btnSaveFile;
	 
	 @FindBy(xpath = "//span[@class='oxd-text oxd-text--span']")
	 public WebElement countRecords;
	 
	 @FindBy(xpath = "(//div[@class='oxd-table-cell oxd-padding-cell'])[12]")
	 public WebElement txtNewFileByte;
	 
	 @FindBy(xpath = "(//div[@class='oxd-table-row oxd-table-row--with-border'])[1]")
	 public List<WebElement> headers;
	 
	 @FindBy(xpath = "//div[@class='oxd-table-row oxd-table-row--with-border']")
	 public List<WebElement> dataRows;
	 
	 	 
	 @FindBy(xpath = "(//div[@class='oxd-table-body']//div[@class='oxd-table-card'])/div")
	 public List<WebElement> tableValues;
	 
	 //@FindBy(xpath = "(//div[@class='oxd-table-body']//div[@class='oxd-table-card'])[\"+i+\"]//div[\"+j+\"]")
	 //public WebElement tableValues;
	 
	 @FindBy(xpath = "(//i[@class='oxd-icon bi-trash'])[2]")
	 public WebElement btnDeleteNewFile;
	 
	 @FindBy(xpath = "//div[@class='orangehrm-modal-footer']//following-sibling::button")
	 public WebElement btnConfirmDelete;
	 
//	 @FindBy(xpath = "//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']")
//	 public WebElement headers;
//	 
//	 @FindBy(xpath = "//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']")
//	 public WebElement headers;
//	 
//	 @FindBy(xpath = "//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']")
//	 public WebElement headers;
//	 
//	 @FindBy(xpath = "//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']")
//	 public WebElement headers;
//	 
//	 @FindBy(xpath = "//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']")
//	 public WebElement headers;
//	 
//	 

		//public static WebElement btnAddFile = driver.findElement(By.xpath("//h6[text()='Attachments']/..//button"));
		//public static WebElement btnBrowse = driver.findElement(By.xpath("//div[@class='oxd-file-button' and text()='Browse']"));
		//public static WebElement txtComment = driver.findElement(By.cssSelector("textarea[placeholder='Type comment here']"));
		//public static WebElement btnSaveFile = driver.findElement(By.xpath("//(//div[@class='oxd-form-actions'])[3]//button[text()=' Save '])"));
		//public static WebElement countRecords = driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span']")); // (2) Records Found
	// public static WebElement txtNewFileByte = driver.findElement(By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'])[12]"));		
		//  public static List<WebElement> tableRows = driver.findElements(By.xpath("//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']//following-sibling::div"));
		
	 //=========== yet to correct
	// public static List<WebElement> headers = driver.findElements(By.xpath("//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']"));
		
	// public static List<WebElement> dataRows = driver.findElements(By.xpath("(//div[@class='oxd-table-body']//div[@class='oxd-table-card'])["+i+"]"));
		//public static List<WebElement> tableValues = driver.findElements(By.xpath("(//div[@class='oxd-table-body']//div[@class='oxd-table-card'])["+i+"]//div["+j+"]"));
		
		
//		//
//		public static WebElement headerFileName = driver.findElement(By.xpath("(//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']//following-sibling::div)[2]"));
//		public static WebElement headerDescription = driver.findElement(By.xpath("//(//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']//following-sibling::div)[3]"));
//		public static WebElement headerDateAdded = driver.findElement(By.xpath("//(//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']//following-sibling::div)[6]"));
//		public static WebElement headerAddedBy = driver.findElement(By.xpath("(//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th']//following-sibling::div)[7]"));
//		public static WebElement txtNewFileName = driver.findElement(By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'])[10]"));
//		

		//public static WebElement btnDeleteNewFile = driver.findElement(By.xpath("(//i[@class='oxd-icon bi-trash'])[2]"));
	//	public static WebElement btnConfirmDelete = driver.findElement(By.xpath("//div[@class='orangehrm-modal-footer']//following-sibling::button"));
		
}
