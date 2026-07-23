package org.task;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertExample extends UtiliyClassEx {
	public static void main(String[] args) throws InterruptedException, IOException, AWTException {
		
		launchBrowser();   
		URL("https://demo.automationtesting.in/Alerts.html");   
		maximize();
	    duration(2000);
	    
	          //TakesScreenshot//
	    TakeScreenShot();
//	       TakesScreenshot screen = (TakesScreenshot)driver;
//           File st=   screen.getScreenshotAs(OutputType.FILE);
//           System.out.println(st);
//           
//           File des = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\target\\ss"+(int)(Math.random()*100)+".png");
//           FileUtils.copyFile(st, des);
	       
	       driver.findElement(By.xpath("//div[@id='OKTab']//button")).click();
	       duration(2000);
	       
	      Alert a   = driver.switchTo().alert();
	      
	   // Alert screenshot //
	      alertScreenShot();
//         Robot r =new Robot();
//         Rectangle screenSize = new Rectangle (Toolkit.getDefaultToolkit().getScreenSize());
//         BufferedImage screenshot = r.createScreenCapture(screenSize);
//         File des1 = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\target\\ss"+(int)(Math.random()*100)+".png");
//         ImageIO.write(screenshot,"png",des1);
         
         duration(2000);
         alertAccept();
	       
	       driver.findElement(By.xpath("//a[@href='#CancelTab']")).click();
	       Thread.sleep(2000);
	  
	       driver.findElement(By.xpath("//div[@id='CancelTab']//button")).click();
	       Thread.sleep(3000);
	       
	       Alert a1 = driver.switchTo().alert();

	    // Alert screenshot //   
	       alertScreenShot();
//	          Robot r1 =new Robot();
//	          Rectangle screenSize2 = new Rectangle (Toolkit.getDefaultToolkit().getScreenSize());
//	          BufferedImage screenshot2 = r1.createScreenCapture(screenSize2);
//	          File des2 = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\target\\ss"+(int)(Math.random()*100)+".png");
//	          ImageIO.write(screenshot2,"png",des2);
	       dismiss();
	       
	       
	       driver.findElement(By.xpath("//a[@href='#Textbox']")).click();
	       
	       driver.findElement(By.xpath("//div[@id='Textbox']//button")).click();
	       duration(2000);
	       
	     String text =   a1.getText();
	     System.out.println(text);
	     
	  // Alert screenshot //
         Robot r2 =new Robot();
         Rectangle screenSize3 = new Rectangle (Toolkit.getDefaultToolkit().getScreenSize());
         BufferedImage screenshot3 = r2.createScreenCapture(screenSize3);
         File des3 = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\target\\ss"+(int)(Math.random()*100)+".png");
         ImageIO.write(screenshot3,"png",des3);
	     
         sedkeys("kavya");
         alertAccept();
          
          
          
          

          
         
          
          
	       
	       
	}

}
