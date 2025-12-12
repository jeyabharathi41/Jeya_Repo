package utils;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class fileSizeConsistencycheck {
	
	String firstFileSize = deleteFileUtils.fileBytes;
	fileUploadUtils fileUploadUtilsObj = new fileUploadUtils();
	screenshotCaptureUtils evidenceCapture = new screenshotCaptureUtils();
	
	public void fileSizeVerify(WebDriver driver) throws IOException {
		
		System.out.println("Initially uploaded file bytes: "+firstFileSize);
	   
	   
	   try {
		   Assert.assertEquals(fileUploadUtilsObj.newFileSize, firstFileSize);
		   System.out.println("File Size consistency verification is successful");
       } catch (AssertionError e) {
           System.out.println("Assertion failed! The error message was: " + e.getMessage());
           evidenceCapture.capturingEvidences(driver);
           System.out.println("Screenshot is captured and stored for file size mismatch");
          
       }
	 
}
}
