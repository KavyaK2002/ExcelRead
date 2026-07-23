package org.task;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class FrameEx extends UtiliyClassEx {
	public static void main(String[] args) throws InterruptedException {
		
		launchBrowser();   
		URL("https://demo.guru99.com/test/guru99home/");   
		maximize();
	    duration(2000);
	    
	    WebElement scroll=driver.findElement(By.xpath("//h3[text()='iFrame will not show if you have adBlock extension enabled']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", scroll);
		Thread.sleep(2000);
		
		WebElement framefirst=driver.findElement(By.xpath("//iframe[@src='https://www.youtube.com/embed/RbSlW8jZFe8']"));
		driver.switchTo().frame(framefirst);
		WebElement play = driver.findElement(By.xpath("(//div[@style='width: 100%; height: 100%; display: block; fill: currentcolor;'])[1]"));
		play.click();
			    	
		
		
	}
	
}