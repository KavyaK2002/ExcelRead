package org.task;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLink {
	
public  void ValidLinkOrNot() {
	WebDriverManager.chromedriver().setup();
	ChromeOptions option = new ChromeOptions();
	option.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(option);
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	 List<WebElement> a =  driver.findElements(By.tagName("a"));
	 Iterator<WebElement> itrator = a.iterator();
	 while(itrator.hasNext()) {
		WebElement links  =  itrator.next();
		String href =  links.getAttribute("href");
		if(href==null || href.isEmpty()) {
			System.out.println("Given string is empty or null");
			
		} else {
			try {
				HttpURLConnection http = (HttpURLConnection)(new URL(href).openConnection());
				http.setRequestMethod("HEAD");
				http.connect();
				int responsecode=http.getResponseCode();
				if(responsecode>=200 || responsecode<300) {
					System.out.println("not a Broken link "+href);
				} else if(responsecode>=300 || responsecode<400) {
					System.out.println("Redirected "+href);
					
				} else if(responsecode>=400 || responsecode<500) {
					System.out.println("Client side error "+ href);
					
				} else if(responsecode>=500 || responsecode<600) {
					System.out.println("Server side error "+href);
				}
				
				
			} catch (MalformedURLException e) {
				e.printStackTrace();
			} catch (IOException e) {
			
				e.printStackTrace();
			}
		}
		 
	 }
	
	
   
}

 
   
}
