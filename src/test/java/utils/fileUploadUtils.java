package utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import objects.leftNavigationPage;
import objects.myInfoPage;



public class fileUploadUtils {
	
	public String newFileSize="";
	public String noOfRecords = "";
	
	WebDriver driver;
	
	public void uploadNewFile(WebDriver driver) throws IOException {
		
		leftNavigationPage navigationPageObj = new leftNavigationPage(driver);
		myInfoPage myInfoPageObj = new myInfoPage(driver);
		screenshotCaptureUtils evidenceCapture = new screenshotCaptureUtils();
		
		navigationPageObj.myInfoOption.click();
		
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
	   
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(myInfoPageObj.btnAddFile)).click();
	    
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		
	    String projectRoot = System.getProperty("user.dir");
        String path = projectRoot + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "NewTestFile.png";
   		System.out.println("New file path is "+path);
     
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		myInfoPageObj.btnInputFile.sendKeys(path);
		myInfoPageObj.txtComment.sendKeys("Automation upload");
		myInfoPageObj.txtComment.sendKeys(Keys.TAB);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
		wait.until(ExpectedConditions.elementToBeClickable(myInfoPageObj.btnSaveFile)).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		newFileSize = myInfoPageObj.txtNewFileByte.getText();
	    System.out.println("Newly added file size is :"+newFileSize);
		noOfRecords = myInfoPageObj.countRecords.getText();
		
		try {
			 Assert.assertEquals(noOfRecords, "(2) Records Found");
			 System.out.println("One new record uploaded successfully");
        } catch (AssertionError e) {
            System.out.println("Assertion failed! The error message was: " + e.getMessage());
            evidenceCapture.capturingEvidences(driver);
            System.out.println("Screenshot is captured and stored for file upload");           
        }
		
	   
}
			
		
}

