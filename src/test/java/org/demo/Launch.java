package org.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Launch {
	
	public static void main(String[] args) throws InterruptedException {
		//chrome//
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(option);
		//to launch the url 
		//driver.get("https://www.facebook.com/login/");
		driver.navigate().to("https://www.facebook.com/login/");
		Thread.sleep(2000);
		// to maximize 
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		//to get the url
		
	    String url =driver.getCurrentUrl();
		System.out.println(url);
		
		if(url.equals("https://www.facebook.com/login/")) {
			System.out.println("URL matched");
		}else {
			System.out.println("URL is not matched");
		}
		// to get title
		String title=driver.getTitle();
		System.out.println(title);
		Thread.sleep(2000);
		driver.manage().window().minimize();
		Thread.sleep(5000);
		//to close the current tab
		driver.close();
		// to close the entire window
		//driver.quit();
		
		
		
	}
	

}
