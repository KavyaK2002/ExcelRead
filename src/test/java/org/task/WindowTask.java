package org.task;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowTask {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(option);
		
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[text()='New Browser Tab']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[text()='New Browser Window']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[text()='New Message Window']")).click();
		Thread.sleep(2000);
		
		String pwin = driver.getWindowHandle();
		Set<String> allwin = driver.getWindowHandles();
		
		for (String x : allwin) {
			if (!x.equals(pwin)) {
				driver.switchTo().window(x);
			}
		}
			
		String text = driver.findElement(By.xpath("//*[text()='Project Details']")).getText();
		System.out.println(text);
		Thread.sleep(2000);
		
		
		
	}

}
