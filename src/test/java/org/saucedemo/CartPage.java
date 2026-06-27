package org.saucedemo;

public class CartPage extends LoginPage {

	public void Cart() {
		
	LoginPage l1=new LoginPage();
	
	 sendkeys(l1.getfirstname(), "Sam");
	sendkeys(l1.getlastname(), "S");
	
	//Zip
	sendkeys(l1.getzip(),"600044");
	
	
	
	
	}
	
}
