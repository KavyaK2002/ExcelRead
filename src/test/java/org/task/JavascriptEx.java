package org.task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavascriptEx extends UtiliyClassEx {
	
	public static void main(String[] args) throws InterruptedException, AWTException {
		
		launchBrowser();
		
		URL("https://www.flipkart.com/");

		maximize();
		
		duration(2000);
		
		    WebElement mobile =  driver.findElement(By.name("q"));
		    redmi(mobile,"redmi");
		   
	        WebElement cancel =  driver.findElement(By.xpath("//span[text()='✕']"));
	        jClick(cancel);
	        
	        robot();
	        
			WebElement scrolldown = driver.findElement(By.xpath("//*[text()='REDMI 15A (Amaze Purple, 64 GB)']"));
			scollDown(scrolldown);
			duration(2000);
			
			WebElement scrollup =    driver.findElement(By.xpath("//*[text()='REDMI A7 Pro 5G (Mist Blue, 64 GB)']"));
			scrollUp(scrollup);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		WebElement name = driver.findElement(By.id("_R_32d9lplcldcpbn6b5ipamH1_"));
//		js.executeScript("arguments[0].setAttribute('value','kavya')", name);
//		Thread.sleep(2000);
//		
//		WebElement pass = driver.findElement(By.xpath("//*[@id='_R_33d9lplcldcpbn6b5ipamH1_']"));
//		js.executeScript("arguments[0].setAttribute('value','ka123')", pass);
//		Thread.sleep(2000);
//		
//		WebElement fget =  driver.findElement(By.xpath("//*[text()='Forgot password?']"));
//		js.executeScript("arguments[0].click()", fget);
		
		
		
		
		
		
	}

}
