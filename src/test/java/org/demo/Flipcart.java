package org.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Flipcart {
	public static void main(String[] args) {
		
				System.setProperty("webdriver.edge.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\msedgedriver.exe");
				EdgeOptions option = new EdgeOptions();
				option.addArguments("--remote-allow-origins=*");
			    WebDriver driver = new EdgeDriver(option);
			    driver.get("https://www.flipkart.com/");
			    
			    String url =driver.getCurrentUrl();
				System.out.println(url);
				
				if(url.equals("https://www.flipkart.com/")) {
					System.out.println("URL matched");
				}else {
					System.out.println("URL is not matched");
				}
				// to get title
				String title=driver.getTitle();
				System.out.println(title);
	}

}
