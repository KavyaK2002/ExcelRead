package org.task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandlingEx  extends UtiliyClassEx{
	public static void main(String[] args) throws InterruptedException, AWTException {

	   launchBrowser();	
		URL("https://www.flipkart.com/");
		maximize();
		duration(2000);  
		    
		    
		    
		   WebElement mobile =  driver.findElement(By.name("q"));
		   redmi(mobile,"Redmi");
	        
	       WebElement cancel =  driver.findElement(By.xpath("//span[text()='✕']"));
			 jClick(cancel);
			 
		   WebElement search =  driver.findElement(By.xpath("(//button[@class='XFwMiH'])[1]"));
		       jClick(search);
			 
	       driver.findElement(By.xpath("(//*[@class ='RG5Slk'])[1]")).click();
	       duration(2000); 
	       
	       String parentWindow = windowHandle();
	       windowHandles(parentWindow);	      
	       duration(3000);
	  
	   WebElement text =  driver.findElement(By.xpath("(//*[@class='v1zwn21l v1zwn24 _1psv1zeb9 _1psv1ze0'])[1]"));
	   txt(text);
	    
			 
			
	}

}
