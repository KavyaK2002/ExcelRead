package org.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class PriceDetails {

	public static void main(String[] args) throws InterruptedException {
		 System.setProperty("webdriver.edge.driver", "C:\\Users\\dell\\eclipse-workspace\\ExclRead\\ChromeDriver\\msedgedriver.exe");

	        EdgeOptions option = new EdgeOptions();
	        option.addArguments("--remote-allow-origins=*");

	        WebDriver driver = new EdgeDriver(option);

	        driver.get("https://www.flipkart.com/");
	        driver.manage().window().maximize();

	        Thread.sleep(2000);

	        WebElement mobile = driver.findElement(By.name("q"));
	        mobile.sendKeys("apple mobile");

	        WebElement cancel = driver.findElement(By.xpath("//span[text()='✕']"));
	        cancel.click();

	        WebElement search = driver.findElement(By.xpath("(//button[@class='XFwMiH'])[1]"));
	        search.click();

	        Thread.sleep(3000);

	        WebElement lowprice = driver.findElement( By.xpath("(//div[contains(@class,'s6YJlm') or contains(text(),'Price -- Low to High')])[2]"));
	        lowprice.click();

	      
	        Thread.sleep(5000);
	        //low to heigh//
	        
	        System.out.println("Accending order / Low to Heigh");

	        List<WebElement> pricess = driver.findElements(
	                By.xpath("//div[@class='hZ3P6w DeU9vF']"));

	        List<Integer> norPrice = new ArrayList<Integer>();
           
	        for (WebElement price : pricess) {

	            String text = price.getText();
	            text = text.replace("₹", "");
	            text = text.replace(",", "");

	            int amount = Integer.parseInt(text);

	            norPrice.add(amount);

	            System.out.println(amount);
	        }

	        System.out.println("Normal Prices : " + norPrice);

	        List<Integer> expectedPrices = new ArrayList<Integer>(norPrice);

	        Collections.sort(expectedPrices);

	        System.out.println("Expected Prices : " + expectedPrices);
              //comparision
	        if (norPrice.equals(expectedPrices)) {
	            System.out.println("PASS - pricess are compare to Low to Heigh");
	        } else {
	            System.out.println("FAIL - prices are not compared");
	        }
	        
	        Thread.sleep(2000);
	        
	        //Decending order
	        WebElement heigh = driver.findElement(By.xpath("(//div[contains(@class,'s6YJlm') or contains(text(),'Price -- High to Low')])[2]"));
	        heigh.click();
	        Thread.sleep(3000);
	        System.out.println("Heigh to low /Decending order");
	        //heigh to low //
	        List<WebElement> heiPrice = driver.findElements(
	                By.xpath("//div[@class='hZ3P6w DeU9vF']"));
	        
	        List<Integer> actualDescPrices = new ArrayList<Integer>();
	        
	        for(int i = 0; i < heiPrice.size(); i++) {

	            String text = heiPrice.get(i).getText();

	            text = text.replace("₹", "");
	            text = text.replace(",", "");
	            int   decprice = Integer.parseInt(text);
	            actualDescPrices.add(decprice);
	            System.out.println(decprice);
	           
	        }
	        System.out.println( "actualDescPrices "+ actualDescPrices);
	        
	    
	        List<Integer> expectPrices = new ArrayList<Integer>(actualDescPrices);
	        Collections.sort(expectPrices, Collections.reverseOrder());
	              System.out.println("expectPrices "+expectPrices);
	              
	              //compare
	        if (actualDescPrices.equals(expectPrices)) {
	            System.out.println("PASS - pricess are compare to High to Low");
	        } else {
	            System.out.println("FAIL - prices are not compared");
	        }
	        
	        
	        

	       
	    
	}
}
