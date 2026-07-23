package org.task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTableEX {
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		 WebDriver driver = new ChromeDriver(option);
         
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		List<WebElement> tableList = driver.findElements(By.tagName("table"));
		System.out.println(tableList.size());
		
	      JavascriptExecutor j = (JavascriptExecutor) driver;
	      j.executeScript("arguments[0].scrollIntoView(true)", tableList.get(0));
	      
	      
	      //to get a Row count in a table
	      //second table 
	     List<WebElement> tableRows =  tableList.get(1).findElements(By.tagName("tr"));
	     System.out.println(tableRows.size());
	     
	     // to get first row table data count //
	    List<WebElement>  thead =  tableList.get(0).findElements(By.tagName("th"));
	    System.out.println(thead.size());
	    
	    
	    //iterating each table row data//
	    for (int i = 0; i <tableRows.size() ; i++) {
	    	List<WebElement> tdatas = tableRows.get(i).findElements(By.tagName("td"));
	    	for (int k = 0; k < tdatas.size(); k++) {
	    		WebElement eachData = tdatas.get(k);
	    	  String text = eachData.getText();
	    
				System.out.println(text);
			}
			
		}
	     
	    
	    // to print specific value from table //
	    
	    for (int i = 0; i <tableRows.size() ; i++) {
	    	List<WebElement> tdatas = tableRows.get(i).findElements(By.tagName("td"));
	    	for (int k = 0; k < tdatas.size(); k++) {
	    		WebElement eachData = tdatas.get(k);
	    	  String text = eachData.getText();
	    	  if (text.equals("Chrome")) {
	    		  System.out.println(text);
	    		  //row position
	              System.out.println("Row position"+ i);	
	              //column position
	              System.out.println("column position"+ k);
			}
	    
			}
			
		}
	    
	    // to print table in row wise//
	    for (int i = 0; i <tableRows.size() ; i++) {
	    	//getting each row //
	    	String text1 =  tableRows.get(i).getText();
	    	System.out.println(text1);
			
		}
	    //for using enhanced for loop 
	    for (WebElement eachData  : tableRows) {
	    	
	    	List<WebElement> tdata = eachData.findElements(By.tagName("td"));
	    	for (WebElement eachTdata : tdata) {
	    	String text2 = 	eachTdata.getText();
	    	System.out.println(text2);
	    		
				
			}
		}
	    
	    
	    
	    // to print second and third row in a table //
	    System.out.println("to print second and third row in a table");
	    for (int i = 1; i < 3; i++) {
	    	List<WebElement> sec_Trd = tableRows.get(i).findElements(By.tagName("td"));
	    	for (int k = 0; k < sec_Trd.size(); k++) {
	    	String text3 = 	sec_Trd.get(k).getText();
	    	System.out.println(text3);
			}
		}
	    
	    // to print second last row values //
	    
	   List<WebElement> slastrow =  tableRows.get(tableRows.size()-2).findElements(By.tagName("td"));
	    for (int i = 0; i < slastrow.size(); i++) {
	    String text4 =	slastrow.get(i).getText();
			System.out.println(text4);
		}
	    
	    // to print second last column value //
	    
        String  slastColumn =  slastrow.get(slastrow.size()-2).getText();
         System.out.println(slastColumn);
	    
	    
	    
	    
	    
	    
	    
		
		
		
		
		
	}

}
