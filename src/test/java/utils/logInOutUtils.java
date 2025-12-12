package utils;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import objects.leftNavigationPage;
import objects.loginPage;
import objects.logoutPage;
import java.io.FileInputStream;


public class logInOutUtils {
	//WebDriver driver;
	

	public void logIntoUrl(WebDriver driver) throws IOException, InterruptedException {
		
		loginPage loginPageObj = new loginPage(driver);
		leftNavigationPage navigationObj = new leftNavigationPage(driver);
		
		FileInputStream reader = new FileInputStream("src/test/resources/testData.properties");
		//FileReader reader=new FileReader("testData.properties");
		Properties props=new Properties();
        props.load(reader);
        System.out.println("Properties file read successfully");
		
        driver.get(props.getProperty("appUrl"));
        Thread.sleep(2000);
        System.out.println("Opened url successfully");
        String uName = props.getProperty("userName");
        String pwd = props.getProperty("password");
        
        System.out.println("User is: "+uName);
        System.out.println("Password is: "+pwd);
        
        loginPageObj.txtusername.sendKeys(uName);
       loginPageObj.txtpassword.sendKeys(pwd);
       loginPageObj.btnLogin.click();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
       String screenAfterLogin = navigationObj.selectedoption.getText();
       System.out.println("Current screen name is "+screenAfterLogin);
	   Assert.assertEquals(screenAfterLogin, "Dashboard");
	   System.out.println("Assertion is successful");
	  
    	}
	
	public void loggingOut(WebDriver driver) {
		logoutPage logOutPageObj = new logoutPage(driver);   
		//Logging Out
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		logOutPageObj.userProfileOptions.click();
		logOutPageObj.btnLogOut.click();
	 
		//driver.close();
	
	}

}
