package org.saucedemo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {

	public LoginPage() {
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="user-name")
	private WebElement txtusername;
	
	@FindBy(id="password")
	private WebElement txtpassword;
	
	
	
	public WebElement getTxtusername() {
		return txtusername;
		
	}
	public WebElement getTxtpassword() {
		return txtpassword;	
	}
	
	
	@FindBy(id="first-name")
	private WebElement frstname;
	
	@FindBy(id="last-name")
	private WebElement lstname;
	
	
	public WebElement getfirstname() {
		return frstname;
		
	}
	public WebElement getlastname() {
		return lstname;	
	}
	
	@FindBy(id="postal-code")
	private WebElement zipcode;
	
	
	public WebElement getzip() {
		return zipcode;	
	}
	
}
