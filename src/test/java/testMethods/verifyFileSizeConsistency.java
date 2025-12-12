package testMethods;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import utils.driverSetup;
import utils.fileSizeConsistencycheck;
import utils.fileUploadUtils;
import utils.logInOutUtils;


@Test(dependsOnMethods = {"manageAttachedFiles"})
//@Test
public class verifyFileSizeConsistency {
	 public WebDriver driver;
		
public void fileSizeValidation() throws InterruptedException, IOException {
	
	
driverSetup setup = new driverSetup();
logInOutUtils login = new logInOutUtils();
fileUploadUtils uploadFile = new fileUploadUtils();
fileSizeConsistencycheck fileSizeCompare = new fileSizeConsistencycheck();
//deleteFileUtils deleteFile = new deleteFileUtils();

        System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
        driver.manage().window().maximize();
		
        System.out.println("Executing scenario 2: File size consistency");
        setup.initializeBrowser(driver); //Initialize driver
        login.logIntoUrl(driver); //Login to UI
		uploadFile.uploadNewFile(driver);	//Uploading new file  
  		fileSizeCompare.fileSizeVerify(driver); //Verifying the file size consistency
		   
	}
	}


