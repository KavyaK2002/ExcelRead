package org.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeDrive {
	public static void main(String[] args) throws InterruptedException {
		//Edge driver//
		System.setProperty("webdriver.edge.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\msedgedriver.exe");
		EdgeOptions option = new EdgeOptions();
		option.addArguments("--remote-allow-origins=*");
	    WebDriver driver = new EdgeDriver(option);
	    
	   // driver.get("https://www.facebook.com/login/");

	    
	    //driver.navigate().to("https://www.facebook.com/login/");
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
