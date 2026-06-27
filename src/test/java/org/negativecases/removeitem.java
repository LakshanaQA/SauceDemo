package org.negativecases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.saucedemo.LoginPage;
import org.saucedemo.SauceDemo;

public class removeitem extends SauceDemo{
	
	public void Remove() {
		
		removeitem r=new removeitem();
	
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
		
		WebElement remove=driver.findElement(By.xpath("//button[text()='Remove']"));
		remove.click();
		
		WebElement checkout= driver.findElement(By.id("checkout"));
		click(checkout);
		
		WebElement con = driver.findElement(By.id("continue"));
		click(con);
		
		WebElement fnameError = driver.findElement(By.xpath("//h3[text()='Error: First Name is required']"));
		System.out.println(fnameError.getText());
		
	}
	

}
