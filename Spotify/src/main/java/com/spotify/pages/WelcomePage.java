package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

@FindBy(xpath="//span[text()='Log in']")
private WebElement LoginLink;
 
public WelcomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void setLogin() {
	LoginLink.click();
}
}
