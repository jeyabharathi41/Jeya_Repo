package utils;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import objects.myInfoPage;

 
public class tableDataRowsUtils {

	public void handlingDataTable (WebDriver driver) {
		
		myInfoPage myInfoPageObj = new myInfoPage(driver);
	
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    WebElement element = myInfoPageObj.countRecords;
	    js.executeScript("arguments[0].scrollIntoView(true);", element); 
				
		List <WebElement> tableHeaders = myInfoPageObj.headers;
		List <String> headerNames = new ArrayList<>();
		for (WebElement header : tableHeaders) {
		    headerNames.add(header.getText());
		    		}
		System.out.println("Table headers are: "+headerNames);
		
		//List<WebElement> rows = myInfoPageObj.tableValues;
		//int noOfAttachments=rows.size();
		
		List <WebElement> values = myInfoPageObj.tableValues;
		int totalAttachments=values.size();
		List <String> tableData = new ArrayList<>();
		for (WebElement value : values) {
			tableData.add(value.getText());
		    		}
		System.out.println("Table values are: "+tableData);
		System.out.println("Total attachment count is "+totalAttachments);
		
		
//		for (int i = 0; i < noOfAttachments; i++) { 
//		    List<WebElement> values = myInfoPageObj.tableValues;
//		    for (int j = 1; j < values.size(); j++) {
//		       // String columnName = headerNames.get(j);
//		        String cellValue = values.get(j).getText();
//		        System.out.println("File row" +i+ "values are: " + cellValue);
//		        
//		        System.out.println("Total file attachment count is "+noOfAttachments);
//		    }
//
//		}

	}

}
