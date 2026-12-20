package com.spotify.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

	public class PasswordPage {
		@FindBy(xpath="//*[@id=\"password\"]")
		private WebElement pwdTextBox;
		
		@FindBy(xpath="//*[text()='Log in']")
		private WebElement loginButton;
		
		public PasswordPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		public void setPwd(String pwd ) {
			pwdTextBox.sendKeys(pwd);
			loginButton.click();
		}
}