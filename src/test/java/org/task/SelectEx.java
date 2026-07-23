package org.task;




import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectEx extends UtiliyClassEx {
	public static void main(String[] args) throws InterruptedException {
		
		launchBrowser();
		URL("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		maximize();
		duration(2000);
		
		
		
		
		//WebElement countries = driver.findElement(By.xpath("//select[@id='select-multiple-native']"));
	    WebElement countries =	driver.findElement(By.id("select-multiple-native"));
//		Select s = new Select(countries);
		boolean multi = isMultiple(countries);
		System.out.println(multi);
		
			//s.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		selectByValue(countries,"Mens Casual Premium Slim Fit T-Shirts ");
			duration(2000);
			
			//s.selectByIndex(0);
			selectByIndex(countries,0);
			duration(2000);
			
			//s.selectByVisibleText("Mens Cotton Jacket...");
			selectByVisibeText(countries,"Mens Cotton Jacket...");
			//Thread.sleep(2000);
			
			List<WebElement> AllOptions = getAllOptions(countries);
//			for (int i = 0; i < AllOptions.size(); i++) {
//				 String text = AllOptions.get(i).getText();
//				
//					 System.out.println(text);	
//			}
			getText1(countries);
		
			duration(2000);
			WebElement fop = firstSelectedOption(countries);
			System.out.println(fop);
			
			List<WebElement> Allopt = getAllSelectedOptions(countries);
//			for (int i = 0; i < Allopt.size(); i++) {
//				String Text = Allopt.get(i).getText();
//				System.out.println(Text);
//				
//			}
			getText(countries);
			duration(2000);
			//deselectAll(countries);
			
			
			//s.deselectByIndex(0);
			deselectByIndex(countries,0);
			duration(2000);
			
			//s.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
			deselectByValue(countries,"Mens Casual Premium Slim Fit T-Shirts ");
			duration(2000);
			
			//s.deselectByVisibleText("Mens Cotton Jacket...");
			deselectByVisibleText(countries,"Mens Cotton Jacket...");
			
			
			
			
			
	}
	

}
