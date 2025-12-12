package utils;

import java.io.File;
import java.io.IOException;

import org.codehaus.plexus.util.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class screenshotCaptureUtils {
 
	public void capturingEvidences(WebDriver driver) throws IOException{
		
		String projectRoot = System.getProperty("user.dir");
        String path = projectRoot + File.separator + "target" + File.separator + "evidences" + File.separator + "FailedAssertion.png";
   		System.out.println("New file path is "+path);
		
	    	TakesScreenshot screenshot = (TakesScreenshot) driver;
		    File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
		    File destFile = new File(path);
			FileUtils.copyFile(srcFile, destFile);
//		} 
//	    catch (IOException e) {
//			System.out.println("Error while capturing screenshot is " + e.getMessage());
//			e.printStackTrace();
//		}
	}

}
