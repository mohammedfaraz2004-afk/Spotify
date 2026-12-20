package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OTPpage {
	@FindBy(xpath="//a[contains(text(),'password')]")
	private WebElement continueWithPass;
	
	public OTPpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void getPassword() {
		continueWithPass.click();
	
	}
 
}