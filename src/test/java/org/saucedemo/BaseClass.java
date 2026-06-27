package org.saucedemo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	public static WebDriver ChromeBrowser() {
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		return driver;
	}
	
	public static void urlLaunch(String url) {
		
		driver.get(url);
		driver.manage().window().maximize();
	}
	
	public static void implictwait(int secs) {
		driver.manage().timeouts().implicitlyWait(secs, TimeUnit.SECONDS);
	}
	public static void sendkeys(WebElement element, String value) {
		element.sendKeys(value);
	}
	public static void click(WebElement element) {
		element.click();
		
	}
	
	public static void alert() {
		driver.switchTo().alert().accept();
	}
	
	////button[@id='add-to-cart-sauce-labs-backpack']
	public static void addtocart(WebElement element) {
		element.click();
		
	}
	
	
}
