package org.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeliniumSetUp {
	public static void main(String[] args) {
		//chrome,edge,firefox
		//System.setProperty("webdriver.gecko.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\geckodriver.exe");
		WebDriverManager.firefoxdriver().setup();
		FirefoxOptions option = new FirefoxOptions();
		
		WebDriver driver = new FirefoxDriver(option);
		driver.get("https://www.facebook.com/login/");
		
		
		
		
		
		
		
		
//		System.setProperty("webdriver.edge.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\msedgedriver.exe");
//		EdgeOptions option = new EdgeOptions();
//		option.addArguments("--remote-allow-origins=*");
//	    WebDriver driver = new EdgeDriver(option);
//	    driver.get("https://www.facebook.com/login/");
//	    
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//System.setProperty("webdriver.chrome.driver",
				//"C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\chromedriver.exe");
				
//		WebDriverManager.chromedriver().setup();
//		ChromeOptions option = new ChromeOptions();
//		option.addArguments("--remote-allow-origins=*");
//		WebDriver driver = new ChromeDriver(option);
//		//to launch the url 
//		driver.get("https://www.facebook.com/login/");
//		
		
	}

}
