package org.task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OldWebTask {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		 WebDriver driver = new ChromeDriver(option);
         
		driver.get("https://demo.guru99.com/test/web-table-element.php#");
		driver.manage().window().maximize();
		
		//Row size /
	
	   int rowSize = driver.findElements(By.xpath("//table[@class='dataTable']//tbody//tr")).size();
	      System.out.println(rowSize);
	      //column size 
	    int columnSize =   driver.findElements(By.xpath("//table[@class='dataTable']//tbody//tr[1]//td")).size();
	   System.out.println(columnSize);
	   
	   
	   
	   for (int i = 1; i <= rowSize; i++) {
		   for (int j = 1; j <= columnSize; j++) {
			  WebElement ele =  driver.findElement(By.xpath("//table[@class='dataTable']//tbody//"
			   		+ "tr["+ i +"]//td["+ j +"]"));
			  String text = ele.getText();
			  System.out.println(text);
			  if(i==3) {
				WebElement ele2 =   driver.findElement(By.xpath("//table[@class='dataTable']//tbody//"
					   		+ "tr["+ i +"]//td["+ (columnSize-1) +"]"));
				String text1 = ele2.getText();
				System.out.println(text1);
				break;
				  
			  }
			
		}
		
	}
	   
	   
	   
	   
	   
	   
	   
	 //Row for loop
		for(int i=1; i<=rowSize; i++) {
			//Column for loop
			for(int j=1; j<=columnSize; j++) {
      WebElement element=driver.findElement(By.xpath("//table[@class='dataTable']//tbody//"
      		+ "tr["+ i +"]//td[" + j +"]"));
				// To Print particular values in table & its Row & column position print
      String text=element.getText();
				if(text.contains("Apollo Hospitals")) {
					System.out.println(text);
					System.out.println(text +"Row value  "+i);
                   System.out.println(text +"Column value  "+j);	
                   rowSize=i;
                   columnSize=j;
				}  
			}
	}    
		
		
		// To print specific row & column of a particular text
				for(int i=1;i<=rowSize; i++) {
					WebElement tablevalue=driver.findElement(By.xpath("//table[@class='dataTable']//tbody"
							+ "//tr["+ i +"]//td[" + columnSize +"]"));
					String tex=tablevalue.getText();
					System.out.println(" Specific column value "+tex);
				}  
				
				
				// To print specific row value of a particular text
				for(int l=1;l<=columnSize; l++) {
					WebElement tablevalue=driver.findElement(By.xpath("//table[@class='dataTable']//tbody//"
							+ "tr["+ rowSize +"]//td[" + l +"]"));
					String tex=tablevalue.getText();
					System.out.println(" Specific row value "+tex);
				}
		
				
				
				
				
				// common xpath for table header
				List<WebElement>tableheaders=driver.findElements(By.xpath("//table[@class='dataTable']//thead//tr//th"));
				WebElement company=driver.findElement(By.xpath("//table[@class='dataTable']//thead//tr//th[text()='Company']"));
				WebElement price=driver.findElement(By.xpath("//table[@class='dataTable']//thead//tr//th[text()='Current Price (Rs)']"));
	   
	             

				int comindexposition=tableheaders.indexOf(company)+1;
			    System.out.println("comindexposition   >>"+comindexposition);
			    
			    int priceindexposition=tableheaders.indexOf(price)+1;
			    System.out.println("priceindexposition   >>"+priceindexposition);
			    
			    
			    for(int k=1;k<=columnSize; k++) {
					WebElement element=driver.findElement(By.xpath("//table[@class='dataTable']//tbody//tr["+ k +"]//td[" + comindexposition +"]"));
					String tex=element.getText();
					System.out.println(" componay column value "+tex);
					
					WebElement element1=driver.findElement(By.xpath("//table[@class='dataTable']//tbody//tr["+ k +"]//td[" + priceindexposition +"]"));
					String tex1=element1.getText();
					System.out.println(" current price column value "+tex1);

					
					
				}

	
	
	
	
	
	}
	
	
	

}
