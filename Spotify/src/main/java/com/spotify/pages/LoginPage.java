package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id="username")
	private WebElement emailTextBox;
	
	@FindBy(xpath="//*[text()=\"Continue\"]")
	private WebElement continueButton;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void setEmail(String email) {
		emailTextBox.sendKeys(email);
		continueButton.click();
	}


}