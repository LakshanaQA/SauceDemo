package org.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class SauceDemo extends  BaseClass {
	
	@Test
	public void Demo() {
		
		WebDriver driver=ChromeBrowser();
		urlLaunch("https://www.saucedemo.com/");
		
		implictwait(10);
		LoginPage l=new LoginPage();
		
		implictwait(10);
		sendkeys(l.getTxtusername(), "standard_user");
		sendkeys(l.getTxtpassword(), "secret_sauce");
		
		WebElement login=driver.findElement(By.id("login-button"));
		click(login);
		
		System.out.println("Logged in successfully");
		
		
		WebElement addtocart=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		click(addtocart);
		
		WebElement clickaddtocart=driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']"));
		click(clickaddtocart);
		
		WebElement checkout= driver.findElement(By.id("checkout"));
		click(checkout);
		
		CartPage c=new CartPage();
		c.Cart();
		
		WebElement con = driver.findElement(By.id("continue"));
		click(con);
		
		WebElement finish=driver.findElement(By.id("finish"));
		click(finish);
		
		
		driver.quit();
	
	}
	
	
	
	
		
		
	}



