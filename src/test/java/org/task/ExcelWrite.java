package org.task;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class ExcelWrite {
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\msedgedriver.exe");
		EdgeOptions option = new EdgeOptions();
		option.addArguments("--remote-allow-origins=*");
	    WebDriver driver = new EdgeDriver(option);
	    
	    driver.get("https://www.flipkart.com/");
	    driver.manage().window().maximize();
	    
	    Thread.sleep(2000);
	   WebElement mobile =  driver.findElement(By.name("q"));
       mobile.sendKeys("Redmi");
       
       WebElement cancel =  driver.findElement(By.xpath("//span[text()='✕']"));
		 cancel.click();
      
		 
	   WebElement search =  driver.findElement(By.xpath("(//button[@class='XFwMiH'])[1]"));
	   search.click();
	   
	  
	  List<WebElement> models =  driver.findElements(By.xpath("(//div[@class='RG5Slk'])"));
		List<WebElement> mobPrice= driver.findElements(By.xpath("(//div[@class='hZ3P6w DeU9vF'])"));
		

	   
	    
		Workbook w = new XSSFWorkbook();
	    Sheet sh = 	w.createSheet("Mobile Details");
	       Row r =  sh.createRow(0);
	       r.createCell(0).setCellValue("Mobile Name");
	       r.createCell(1).setCellValue("Price");
	       
	       
	       for(int i=0; i < models.size();i++) {
	    	  String Mobile =  models.get(i).getText();
	    	   String price = mobPrice.get(i).getText();
	    	   System.out.println("mobiles : "+Mobile);
	    	   System.out.println("price : "+price);
	    	   
	    	Row row =    sh.createRow(i+1);
	    	row.createCell(0).setCellValue(Mobile);
	    	row.createCell(1).setCellValue(price);
	       }
	       
	       File file = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\MobileList.xlsx");
	       FileOutputStream stream = new FileOutputStream(file);
	       w.write(stream);
	      

	       System.out.println("Excel file created");

	      
	}

}


