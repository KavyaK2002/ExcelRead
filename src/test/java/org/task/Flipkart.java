package org.task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Flipkart {
	public static void main(String[] args) throws InterruptedException {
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
		                
		

		               for(int i=0;i<models.size();i++) {
						String phones =  models.get(i).getText();
						   String price = mobPrice.get(i).getText();
						   String classes =  models.get(i).getAttribute("class");
						       
						   System.out.println("Models : "+phones);
						   System.out.println("Price : "+price);
						   System.out.println("Attribute : "+classes);
						   System.out.println("----------------------------");
						   
						  
				  } 
	}

}
