package org.task;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UtiliyClassEx {
	
	static WebDriver driver;
	static JavascriptExecutor js = (JavascriptExecutor)driver;
	  static Actions a = new Actions(driver);
	static Workbook workbook;
	static Sheet sheet;
	  
	//1//
	public static void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		 driver = new ChromeDriver(option);
	}
     //2//
	public static void URL(String url) {
	  driver.get(url);
		
	}
	//3//
	public static void maximize() {
		driver.manage().window().maximize();
	}
	//4//
	public static void duration(int time ) throws InterruptedException {
		Thread.sleep(time);
		
	}
	//5//
	public static void redmi(WebElement ele ,String Val) {
		ele.sendKeys(Val);
		
	}
	//6//
	public static void jClick(WebElement ele) {
		 JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", ele);
		
	}
	//7//
	public static void robot() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
	}
	//8//
	public static void scollDown(WebElement ele) {
		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		
	}
	//9//
	public static void scrollUp(WebElement ele) {
		js.executeScript("arguments[0].scrollIntoView(false)", ele);
		
	}
	//10//
	public static String windowHandle() {
	    return driver.getWindowHandle();
	}
    //11//
	public static void windowHandles(String parentWindow) {
	    Set<String> allWindows = driver.getWindowHandles();

	    for (String window : allWindows) {
	        if (!window.equals(parentWindow)) {
	            driver.switchTo().window(window);
	            break;
	        }
	    }
	}
	//12//
	public static void txt(WebElement ele) {
	    System.out.println(ele.getText());
	}
	//13//
	public static void moveToElement(WebElement ele) {
		// Actions a = new Actions(driver);
		a.moveToElement(ele).perform();
		
		
	}
	//14//
	public static void giftCard(WebElement ele) {
		 Actions a = new Actions(driver);
		a.click(ele).perform();
		
	}
	//15//
	public static void sendKeysWithShift(WebElement ele, String value) {
	    Actions a = new Actions(driver);
	    a.keyDown(ele, Keys.SHIFT)
	     .sendKeys(ele, value)
	     .keyUp(ele, Keys.SHIFT)
	     .perform();
	}
	//16//
	public static void oppoClick(WebElement ele) {
		Actions a = new Actions(driver);
		a.click(ele).perform();
	}
	//17//
	public static void dragAndDrop(WebElement source, WebElement target) {
		Actions a = new Actions(driver);
		a.dragAndDrop(source, target).perform();
		
	}
	//18//
	public static void contextClick(WebElement target) {
		Actions a = new Actions(driver);
		a.contextClick(target).perform();
	}
    //19//
	public static void doubleClick(WebElement target) {
		Actions a = new Actions(driver);
		a.doubleClick(target).perform();
		
	}
	//20//
	public static boolean isMultiple(WebElement ele) {
		Select s = new Select(ele);
		return s.isMultiple();
		
	}
	//21//
	public static void selectByValue(WebElement ele, String Value) {
		Select s = new Select(ele);
		s.selectByValue(Value);
		
	}
	//22//
	public static void selectByIndex(WebElement ele,int index) {
		Select s = new Select(ele);
		s.selectByIndex(index);
		
	}
	//23//
	public static void selectByVisibeText(WebElement ele, String text) {
		Select s = new Select(ele);
		s.selectByVisibleText(text);
		
	}
	//24//
	public static List<WebElement> getAllOptions(WebElement ele) {
		Select s = new Select(ele);
		return s.getOptions();
		
	}
	//25//
	public static WebElement firstSelectedOption(WebElement ele) {
		Select s = new Select(ele);
		return s.getFirstSelectedOption();
	}
	//26//
	public static List<WebElement> getAllSelectedOptions(WebElement ele) {
		Select s = new Select(ele);
		return s.getAllSelectedOptions();
		
	}
	//27//
	public static void deselectAll(WebElement ele) {
		Select s = new Select(ele);
		s.deselectAll();
		
	}
	//28//
	public static void getText(WebElement ele) {
		List<WebElement> Allopt = getAllSelectedOptions(ele);
		for (int i = 0; i < Allopt.size(); i++) {
			String Text = Allopt.get(i).getText();
			System.out.println(Text);
			
		}
		
	}
	//29//
	public static void getText1(WebElement ele) {
		List<WebElement> AllOptions = getAllOptions(ele);
		for (int i = 0; i < AllOptions.size(); i++) {
			 String text = AllOptions.get(i).getText();
			
				 System.out.println(text);	
		}
		
	}
		
	//30//
	public static void deselectByIndex(WebElement ele,int index) {
		Select s = new Select(ele);
		s.deselectByIndex(index);
		
	}
	//31//
	public static void deselectByValue(WebElement ele,String value) {
		Select s = new Select(ele);
		s.deselectByValue(value);
		
	}
	//32//
	public static void deselectByVisibleText(WebElement ele,String text) {
		Select s = new Select(ele);
		s.selectByVisibleText(text);
		
		
	}
	//33//
	public static void TakeScreenShot() throws IOException {
		TakesScreenshot screen = (TakesScreenshot)driver;
		File st = screen.getScreenshotAs(OutputType.FILE);
		File des = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\target\\ss"+(int)(Math.random()*100)+".png");
        FileUtils.copyFile(st, des);
		
	}
	
	//34//
	public static void alertScreenShot() throws AWTException, IOException {
		Robot r =new Robot();
        Rectangle screenSize = new Rectangle (Toolkit.getDefaultToolkit().getScreenSize());
        BufferedImage screenshot = r.createScreenCapture(screenSize);
        File des1 = new File("C:\\Users\\dell\\eclipse-workspace\\ExclRead\\target\\ss"+(int)(Math.random()*100)+".png");
        ImageIO.write(screenshot,"png",des1);
		
	}
	//35//
	public static void alertAccept() {
		Alert a   = driver.switchTo().alert();
		a.accept();
		
	}
	//36//
	public static void dismiss() {
		Alert a   = driver.switchTo().alert();
		a.dismiss();
	}
	//37//
	public static void sedkeys(String value) {
		Alert a   = driver.switchTo().alert();
		a.sendKeys(value);
		
	}
	//38//
	public static void select() throws AWTException {
         Robot r = new Robot();
		
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	//39//
	public static void cut() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_X);
		r.keyRelease(KeyEvent.VK_X);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	//40//
	public static void Tab() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		
	}
	//41//
	public static void paste() throws AWTException {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	
	//42//
	public static void openXL(String path ,String sheetName) throws IOException {
		File file = new File(path);
	    FileInputStream stream = new FileInputStream(file);
	    
	    workbook = new XSSFWorkbook(stream);
	    sheet = workbook.getSheet(sheetName);
		
		
	}
	//43//
	public static int getRows() {
		return sheet.getPhysicalNumberOfRows();
		
	}
	//44//
	public static int getCells(int rowNum) {
	Row row =	sheet.getRow(rowNum);
		return row.getPhysicalNumberOfCells();
		
	}
	//45//
	public static void closeXL() throws IOException {
		workbook.close();
		
		
	}
	
	
	
	
	
	
	
	

	
	}
	

	

