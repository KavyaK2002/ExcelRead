package org.task;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionsEx extends UtiliyClassEx {
	public static void main(String[] args) throws InterruptedException {
		
		launchBrowser();
		URL("https://doubleclicktest.com/");
		maximize();

      Thread.sleep(3000);
		       		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
//		        //doubleclick
//		        //Actions a = new Actions(driver);
//		     WebElement clk =   driver.findElement(By.id("click"));
//		     doubleClick(clk);
//		     
//		     //a.doubleClick(clk).perform();
		     
		        
		        
		        
		        
		        
		        
		        
		        
		        
		     
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
//		        //drag and drop
//		       
//		        
//		   WebElement bank =      driver.findElement(By.xpath("//a[contains(text(),' BANK ')]"));   
//		   WebElement placeholder = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
//	
//		   dragAndDrop(bank,placeholder);
//		   duration(2000);  
//		      
//		      
//		     WebElement price=driver.findElement(By.xpath("(//a[@class='button button-orange'])[2]"));
//		     WebElement placeholder1=driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
//	
//		     dragAndDrop(price,placeholder1);
//		      duration(2000);  
//		      
//		  WebElement sales = driver.findElement(By.xpath("(//a[@class='button button-orange'])[6]"));
//		 WebElement pace3 =   driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
//	
//		dragAndDrop(sales,pace3);
//		duration(2000);
//		 
//		WebElement price1 = driver.findElement(By.xpath("(//a[@class='button button-orange'])[4]"));
//	    WebElement place4 = driver.findElement(By.xpath("(//div[@class='ui-widget-content'])[5]"));
//	   
//	    dragAndDrop(price1,place4);
//	    //contextclick
//	    contextClick(price1);
	    
		  
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		          
	
		        driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		        WebElement mobile = driver.findElement(By.name("q"));
		        //mobile.sendKeys("mobiles",Keys.ENTER);
		        sendKeysWithShift(mobile, "mobiles");
		        

		      ///move to element
		        
		      WebElement login =   driver.findElement(By.xpath("(//a[@class='K05FV0'])[1]"));
		      moveToElement(login);
		      duration(2000);
		     
		     WebElement gift =   driver.findElement(By.xpath("//div[text()='Gift Cards']"));
		     giftCard(gift);
		    
		    ///tasks 
		    
		  WebElement electro=  driver.findElement(By.xpath("//span[text()='Electronics']"));
		  moveToElement(electro);
		    duration(2000);
		    
		
		 WebElement oppo =  driver.findElement(By.xpath("//a[@title='OPPO']"));
		 oppoClick(oppo);
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
	}

}
