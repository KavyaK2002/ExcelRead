package org.task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RobotExample extends UtiliyClassEx {
	
	public static void main(String[] args) throws InterruptedException, AWTException {
		
		launchBrowser();
		
		URL("https://www.instagram.com/");
		maximize();
		duration(2000);
		
		
		driver.findElement(By.id("_R_32d9lplcldcpbn6b5ipamH1_")).sendKeys("Kavya");
		select();
		
//		Robot r = new Robot();
//		r.keyPress(KeyEvent.VK_CONTROL);
//		r.keyPress(KeyEvent.VK_A);
//		r.keyRelease(KeyEvent.VK_A);
//		r.keyRelease(KeyEvent.VK_CONTROL);
		duration(3000);
		
		cut();
//		r.keyPress(KeyEvent.VK_CONTROL);
//		r.keyPress(KeyEvent.VK_X);
//		r.keyRelease(KeyEvent.VK_X);
//		r.keyRelease(KeyEvent.VK_CONTROL);
		
		duration(3000);
		Tab();
//		r.keyPress(KeyEvent.VK_TAB);
//		r.keyRelease(KeyEvent.VK_TAB);
		
		duration(3000);
		paste();
//		r.keyPress(KeyEvent.VK_CONTROL);
//		r.keyPress(KeyEvent.VK_V);
//		r.keyRelease(KeyEvent.VK_V);
//		r.keyRelease(KeyEvent.VK_CONTROL);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		 Actions a = new Actions(driver);
//		 
//	        WebElement mobile = driver.findElement(By.name("q"));
//	        //mobile.sendKeys("mobiles",Keys.ENTER);
//	        a.keyDown(mobile, Keys.SHIFT).sendKeys(mobile,"mobiles").keyUp(mobile, Keys.SHIFT).perform();
//
//	        driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
//	        Thread.sleep(2000);
//	        
//	        a.contextClick().perform();
//
//	        
//	        Robot r = new Robot();
//	        for(int i = 0; i<4;i++) {
//	        	r.keyPress(KeyEvent.VK_DOWN);
//		        r.keyRelease(KeyEvent.VK_DOWN);
//	        }
//	        
//	    r.keyPress(KeyEvent.VK_ENTER); 
//	    r.keyRelease(KeyEvent.VK_ENTER);
//	}
	}
}
