package testMethods;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import utils.deleteFileUtils;
import utils.driverSetup;
import utils.fileUploadUtils;
import utils.logInOutUtils;
import utils.tableDataRowsUtils;

public class manageAttachment {
	 WebDriver driver;

	@Test
public void manageAttachedFiles() throws InterruptedException, IOException {
	
driverSetup setup = new driverSetup();
logInOutUtils login = new logInOutUtils();
fileUploadUtils uploadFile = new fileUploadUtils();
tableDataRowsUtils tableCheck = new tableDataRowsUtils();
deleteFileUtils deleteFile = new deleteFileUtils();

        System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        System.out.println("Executing scenario 1: Attachment Management");		
           setup.initializeBrowser(driver); //Initialize driver
           login.logIntoUrl(driver); //Login to UI
		   uploadFile.uploadNewFile(driver);	//Uploading new file  
  		   tableCheck.handlingDataTable(driver); //Verifying attachment table
  		   deleteFile.deletingAttachment(driver); //Deleting the newly added file
		   login.loggingOut(driver); //Logging out from UI
//	
//		    
		    }
		    
		    	
		  
	}

