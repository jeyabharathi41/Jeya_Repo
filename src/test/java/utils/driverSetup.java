package utils;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
public class driverSetup {
	
	public WebDriver driver;
	
	public void initializeBrowser(WebDriver driver) throws InterruptedException {
		
//	System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\chromedriver-win64\\chromedriver.exe");
//		driver = new ChromeDriver();
//        driver.manage().window().maximize();
		
        System.out.println("Opened browser successfully");
      //  loginPage loginPageObj = new loginPage(driver);
        //this.driver=driver;
	}
	
	
	

}
