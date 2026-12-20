package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlayListPage {
	@FindBy(xpath="//input[@Placeholder='Search']")
	private WebElement searchSongTextBox;
	@FindBy(xpath="//*[@aria-label='Play Tere Liye by Atif Aslam, Shreya Ghoshal, Sachin Gupta, Sameer Anjaan']")
	private WebElement LikeFirstSongbutton;
	@FindBy(xpath="//*[contains(text( ),'Added to')]")
	private WebElement addToLikeMessage;
	
	public PlayListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void searchSong(String song) {
		searchSongTextBox.sendKeys(song);
	}

	public void addSongToPlaylist() {
		LikeFirstSongbutton.click();
	}
	public String verifySongLiked() {
		return addToLikeMessage.getText();
	}
	public boolean verifyMesaageDisplayed()
	{
		boolean res=addToLikeMessage.isDisplayed();
		return res;
	}
	}
