package org.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Locators {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\msedgedriver.exe");
		EdgeOptions option = new EdgeOptions();
		option.addArguments("--remote-allow-origins=*");
	    WebDriver driver = new EdgeDriver(option);
	    driver.get("https://www.chennaisuperkings.com/");
	    
	   
//	    driver.get("https://www.facebook.com/login/");
	    driver.manage().window().maximize();
	    
//	    List<WebElement> username = driver.findElements(By.tagName("input"));
//	    System.out.println(username.size());
//	    WebElement ele = username.get(0);
//	    ele.sendKeys("Kavya");
//	 
//	   WebElement password =  driver.findElement(By.name("pass "));
//	   password.sendKeys("Kavya@123");
	   
	    
	    
	  WebElement login =  driver.findElement(By.className("loginBtn"));
	  login.click();
	  
	  WebElement tell =  driver.findElement(By.id("phone"));
	  tell.sendKeys("945654357");
	 
	  WebElement pin = driver.findElement(By.name("loginPinField"));
	  pin.sendKeys("123");
	 
	  List<WebElement> forgot =  driver.findElements(By.tagName("span"));
	  System.out.println(forgot.size());
	  for (WebElement span : forgot) {
		  String text = span.getText();
		  if(text.equals("Forgot Password?")) {
			  span.click();
			 
			  
		  }
	  }
	  
	
	    Thread.sleep(2000);
	    driver.quit();
	}

}
