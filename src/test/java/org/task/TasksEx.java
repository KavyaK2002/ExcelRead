


package org.task;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TasksEx {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//Action class //
		//first Dropdown//
		Actions a = new Actions(driver);
		WebElement icon = driver.findElement(By.xpath("//span[contains(@class,'mbsc-select-icon ')]"));
		a.click(icon).perform();
		Thread.sleep(1000);
		
		WebElement book = driver.findElement(By.xpath("//div[text()='Books']"));
		a.moveToElement(book).click().perform();
		Thread.sleep(2000);
	
		WebElement movie = driver.findElement(By.xpath("//div[text()='Movies, Music & Games']"));
		a.click(movie).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Electronics & Computers']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Home, Garden & Tools']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//div[text()='Health & Beauty']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//div[text()='Toys, Kids & Baby']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//div[text()='Clothing & Jewelry']")).click();
		Thread.sleep(2000);
		
	    WebElement sports = driver.findElement(By.xpath("//div[text()='Sports & Outdoors']"));
        a.click(sports).perform();
        
        Robot r = new Robot();
        driver.findElement(By.xpath("//div[@role='listbox']"));
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        
  //second dropdown
        
       WebElement title =  driver.findElement(By.xpath("//select[@id='inputGroupSelect03']"));
       Select s = new Select(title);
       
       s.selectByIndex(1);
       Thread.sleep(2000);
       
       s.selectByValue("3");
       Thread.sleep(2000);
       
       s.selectByVisibleText("Mr.");
       Thread.sleep(2000);
       
       List<WebElement> AllTit = s.getOptions();
       for (int i = 0; i < AllTit.size(); i++) {
    	String titles =    AllTit.get(i).getText();
    	System.out.println(titles);
		
	}
        
	
		
	}

}
