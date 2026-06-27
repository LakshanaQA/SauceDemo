package org.negativecases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.saucedemo.BaseClass;
import org.saucedemo.LoginPage;

public class login extends LoginPage {
	
	
	public void Login() {
		
		WebDriver driver=ChromeBrowser();
		urlLaunch("https://www.saucedemo.com/");
		
		implictwait(10);
		
		WebElement login=driver.findElement(By.id("login-button"));
		click(login);
		
		WebElement error = driver.findElement(By.xpath("//h3[text()='Epic sadface: Username is required']"));
		System.out.println(error.getText());
		
		driver.quit();
		
		
	}
	
	public void invalidPassword() {
		WebDriver driver=ChromeBrowser();
		urlLaunch("https://www.saucedemo.com/");
		
		implictwait(10);
		
		LoginPage l=new LoginPage();
		sendkeys(l.getTxtusername(), "standard_user");
		
		WebElement login=driver.findElement(By.id("login-button"));
		click(login);
		
		WebElement error = driver.findElement(By.xpath("//h3[text()='Epic sadface: Password is required"));
		System.out.println(error.getText());
		
		driver.quit();
		
	}

}
