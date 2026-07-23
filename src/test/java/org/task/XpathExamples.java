package org.task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathExamples {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
         WebDriver driver = new ChromeDriver(option);
		driver.get("https://www.chennaisuperkings.com/");
		driver.manage().window().maximize();
		
		//using contains --- Attribute
		WebElement login = driver.findElement(By.xpath("(//span[contains(@class,'text-uppercase')])[1]"));
		login.click();
		
		WebElement phone = driver.findElement(By.xpath("//input[contains(@id,'phone')]"));
		phone.sendKeys("9493604254");
		
		WebElement pin = driver.findElement(By.xpath("//input[contains(@type,'password')]"));
		pin.sendKeys("8512");
		Thread.sleep(2000);
		WebElement close = driver.findElement(By.xpath("//mat-icon[contains(text(),'close')]"));
		close.click();
		
		//using contains ----- text
		WebElement text = driver.findElement(By.xpath("//h5[contains(text(),'Samson, Dube picked for Ireland and England T20Is, Asian Games; Sooryavanshi earns maiden call-up')]"));	
		String textValue=  text.getText();
		System.out.println(textValue);
		
		//OR Gate
		WebElement cskTV = driver.findElement(By.xpath("(//a[@class='headerFont' or @class='hjut'] )[4]"));
		cskTV.click();
	     
	     //AND Gate
	    WebElement player =  driver.findElement(By.xpath("//input[@type='text' and @class='input w-100 lh-2 fw-semibold']"));
	    player.sendKeys("MS Doni");
	    Thread.sleep(2000);
	    // AND & OR Gate
	    WebElement news = driver.findElement(By.xpath("(//a[(contains(@class,'headerFont') and text()='NEWS') or contains(@href,'news')])[1]"));
	    news.click();
	    
		//Starts-With
	  // WebElement text1 =  driver.findElement(By.xpath("//p[starts-with(text(),'Shreyas Iyer has been')]"));//
	  //String txt =  text1.getText();
	 // System.out.println(txt);
	}

}
