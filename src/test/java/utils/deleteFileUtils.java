package utils;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import objects.myInfoPage;

public class deleteFileUtils{
	
		public static String fileBytes = "";
		WebDriver driver;
	
	public void deletingAttachment(WebDriver driver) throws IOException {
		// TODO Auto-generated method stub
		myInfoPage myInfoPageObj = new myInfoPage(driver);
		fileUploadUtils fileUploadUtilsObj = new fileUploadUtils();
		screenshotCaptureUtils evidenceCapture = new screenshotCaptureUtils();
		
		fileBytes = fileUploadUtilsObj.newFileSize;
		String attachmentCount = fileUploadUtilsObj.noOfRecords;
		
		myInfoPageObj.btnDeleteNewFile.click();
		myInfoPageObj.btnConfirmDelete.click();
		   JavascriptExecutor js = (JavascriptExecutor) driver;
		   
		    WebElement element = myInfoPageObj.countRecords;
		    js.executeScript("arguments[0].scrollIntoView(true);", element); 
		    attachmentCount = myInfoPageObj.countRecords.getText();
		   
		    List <WebElement> values = myInfoPageObj.tableValues;
			int totalAttachments=values.size();
			System.out.println("Total attachment count after deletion is "+totalAttachments);
			
			try {
				Assert.assertEquals(attachmentCount, "(1) Record Found");
				System.out.println("One record is deleted successfully");
	        } catch (AssertionError e) {
	            System.out.println("Assertion failed! The error message was: " + e.getMessage());
	            evidenceCapture.capturingEvidences(driver);
	            System.out.println("Screenshot is captured and stored for file deletion");
	           
	        }
			}

	}

