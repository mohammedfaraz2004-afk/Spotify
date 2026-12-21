//package com.spotify.pages;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//public class PlayListPage {
//	@FindBy(xpath="//input[@Placeholder='Search']")
//	private WebElement searchSongTextBox;
//	@FindBy(xpath="//*[@aria-label='Play Tere Liye by Atif Aslam, Shreya Ghoshal, Sachin Gupta, Sameer Anjaan']")
//	private WebElement LikeFirstSongbutton;
//	@FindBy(xpath="//*[contains(text( ),'Added to')]")
//	private WebElement addToLikeMessage;
//	
//	public PlayListPage(WebDriver driver) {
//		PageFactory.initElements(driver, this);
//	}
//	public void searchSong(String song) {
//		searchSongTextBox.sendKeys(song);
//	}
//
//	public void addSongToPlaylist() {
//		LikeFirstSongbutton.click();
//	}
//	public String verifySongLiked() {
//		return addToLikeMessage.getText();
//	}
//	public boolean verifyMesaageDisplayed()
//	{
//		boolean res=addToLikeMessage.isDisplayed();
//		return res;
//	}
//	}





package com.spotify.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlayListPage {
	WebDriver driver;

	// --- Friend's Original Locators ---
	@FindBy(xpath="//input[@Placeholder='Search']")
	private WebElement searchSongTextBox;
	@FindBy(xpath="//*[@aria-label='Play Tere Liye by Atif Aslam, Shreya Ghoshal, Sachin Gupta, Sameer Anjaan']")
	private WebElement LikeFirstSongbutton;
	@FindBy(xpath="//*[contains(text( ),'Added to')]")
	private WebElement addToLikeMessage;

	// --- Navigation & Search ---
	@FindBy(xpath="//input[@data-testid='search-input']")
	private WebElement globalSearchInput;

	@FindBy(xpath="//div[@data-testid='top-result-card']")
	private WebElement topResultCard;

	// --- Playlist Creation & Editing ---
	@FindBy(xpath="//button[contains(@aria-label,'Create playlist or folder')]")
	private WebElement createPlusButton;

	@FindBy(xpath="//span[text()='Create a new playlist']")
	private WebElement createNewPlaylistOption;

	@FindBy(xpath="//button[@data-testid='entityTitle']")
	private WebElement playlistTitleHeader;

	@FindBy(xpath="//input[@data-testid='playlist-edit-details-name-input']")
	private WebElement playlistNameInput;

	@FindBy(xpath="//button[@data-testid='playlist-edit-details-save-button']")
	private WebElement savePlaylistDetailsBtn;

	@FindBy(xpath="//input[@placeholder='Search for songs or episodes']")
	private WebElement playlistInlineSearchInput;

	@FindBy(xpath="(//button[@data-testid='add-to-playlist-button'])[1]")
	private WebElement firstAddToPlaylistBtn;

	// --- Player Bar Controls ---
	@FindBy(xpath="//button[@data-testid='control-button-playpause']")
	private WebElement playerPlayPauseBtn;

	@FindBy(xpath="//button[@data-testid='control-button-skip-forward']")
	private WebElement nextSongBtn;

	@FindBy(xpath="//button[@data-testid='control-button-queue']")
	private WebElement queueBtn;

	@FindBy(xpath="//div[@data-testid='now-playing-widget']//a[@data-testid='context-item-link']")
	private WebElement nowPlayingSongTitle;

	@FindBy(xpath="//div[@data-testid='now-playing-widget']//a[@data-testid='context-item-info-artist']")
	private WebElement nowPlayingArtistName;

	public PlayListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// --- Friend's Original Methods ---
	public void searchSong(String song) {
		searchSongTextBox.sendKeys(song);
	}

	public void addSongToPlaylist() {
		LikeFirstSongbutton.click();
	}

	public String verifySongLiked() {
		return addToLikeMessage.getText();
	}

	public boolean verifyMesaageDisplayed() {
		return addToLikeMessage.isDisplayed();
	}

	// --- Reusable Helpers for TC 1 to TC 11 ---
	public void searchGlobally(String query) throws InterruptedException {
		globalSearchInput.click();
		globalSearchInput.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
		globalSearchInput.sendKeys(query);
		Thread.sleep(2000);
	}

	public void clickTopResult() throws InterruptedException {
		topResultCard.click();
		Thread.sleep(2000);
	}

	public void likeFirstSearchResultSong() throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement firstRow = driver.findElement(By.xpath("(//div[@data-testid='tracklist-row'])[1]"));
		act.moveToElement(firstRow).perform();
		firstRow.findElement(By.xpath(".//button[@data-testid='add-button']")).click();
		Thread.sleep(1000);
	}

	public void playFirstSearchResultSong() throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement firstRow = driver.findElement(By.xpath("(//div[@data-testid='tracklist-row'])[1]"));
		act.moveToElement(firstRow).perform();
		firstRow.findElement(By.xpath(".//button[@data-testid='play-button']")).click();
		Thread.sleep(1500);
	}

	public void openLibraryItem(String itemName) throws InterruptedException {
		driver.findElement(By.xpath("//div[contains(@aria-label,'Your Library')]//span[text()='" + itemName + "']")).click();
		Thread.sleep(2000);
	}

	public void filterLibraryBy(String filterName) throws InterruptedException {
		driver.findElement(By.xpath("//div[contains(@aria-label,'Your Library')]//span[text()='" + filterName + "']")).click();
		Thread.sleep(1500);
	}

	public boolean isSongInTracklist(String songName) {
		List<WebElement> rows = driver.findElements(By.xpath("//div[@data-testid='tracklist-row']//div[text()='" + songName + "']"));
		return !rows.isEmpty();
	}

	public void createAndNamePlaylist(String playlistName) throws InterruptedException {
		createPlusButton.click();
		createNewPlaylistOption.click();
		Thread.sleep(1500);
		playlistTitleHeader.click();
		playlistNameInput.clear();
		playlistNameInput.sendKeys(playlistName);
		savePlaylistDetailsBtn.click();
		Thread.sleep(1500);
	}

	public void editPlaylistName(String newName) throws InterruptedException {
		playlistTitleHeader.click();
		playlistNameInput.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
		playlistNameInput.sendKeys(newName);
		savePlaylistDetailsBtn.click();
		Thread.sleep(1500);
	}

	public void uploadPlaylistCoverImage(String absoluteImagePath) throws InterruptedException {
		playlistTitleHeader.click();
		WebElement fileInput = driver.findElement(By.xpath("//input[@type='file' and contains(@accept,'image')]"));
		fileInput.sendKeys(absoluteImagePath);
		Thread.sleep(1500);
		savePlaylistDetailsBtn.click();
		Thread.sleep(1500);
	}

	public void addSongViaPlaylistInlineSearch(String songName) throws InterruptedException {
		playlistInlineSearchInput.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
		playlistInlineSearchInput.sendKeys(songName);
		Thread.sleep(1500);
		firstAddToPlaylistBtn.click();
		Thread.sleep(1000);
	}

	public void playSongInTracklist(String songName) throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement songRow = driver.findElement(By.xpath("//div[@data-testid='tracklist-row'][.//div[text()='" + songName + "']]"));
		act.moveToElement(songRow).perform();
		songRow.findElement(By.xpath(".//button[@data-testid='play-button']")).click();
		Thread.sleep(1500);
	}

	public void playFirstTrackInTracklist() throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement firstRow = driver.findElement(By.xpath("(//div[@data-testid='tracklist-row'])[1]"));
		act.moveToElement(firstRow).perform();
		firstRow.findElement(By.xpath(".//button[@data-testid='play-button']")).click();
		Thread.sleep(1500);
	}

	public void toggleLikeOnTrack(String songName) throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement songRow = driver.findElement(By.xpath("//div[@data-testid='tracklist-row'][.//div[text()='" + songName + "']]"));
		act.moveToElement(songRow).perform();
		songRow.findElement(By.xpath(".//button[@data-testid='add-button']")).click();
		Thread.sleep(1000);
	}

	public void addSongToQueueFromTracklist(String songName) throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement songRow = driver.findElement(By.xpath("//div[@data-testid='tracklist-row'][.//div[text()='" + songName + "']]"));
		act.moveToElement(songRow).perform();
		songRow.findElement(By.xpath(".//button[@data-testid='more-button']")).click();
		driver.findElement(By.xpath("//span[text()='Add to queue']")).click();
		Thread.sleep(1000);
	}

	public void removeSongFromPlaylist(String songName) throws InterruptedException {
		Actions act = new Actions(driver);
		WebElement songRow = driver.findElement(By.xpath("//div[@data-testid='tracklist-row'][.//div[text()='" + songName + "']]"));
		act.moveToElement(songRow).perform();
		songRow.findElement(By.xpath(".//button[@data-testid='more-button']")).click();
		driver.findElement(By.xpath("//span[text()='Remove from this playlist']")).click();
		Thread.sleep(1000);
	}

	public void clickFollowOrSaveButton() throws InterruptedException {
		driver.findElement(By.xpath("//div[@data-testid='action-bar-row']//button[text()='Follow' or @data-testid='add-button']")).click();
		Thread.sleep(1500);
	}

	public void openPlaybackQueue() throws InterruptedException {
		queueBtn.click();
		Thread.sleep(1500);
	}

	public void clickNextSong() throws InterruptedException {
		nextSongBtn.click();
		Thread.sleep(2000);
	}

	public void clickArtistLinkFromSearchOrPlayer(String artistName) throws InterruptedException {
		driver.findElement(By.xpath("//a[text()='" + artistName + "']")).click();
		Thread.sleep(2000);
	}

	public String getNowPlayingSongTitle() {
		return nowPlayingSongTitle.getText();
	}

	public String getNowPlayingArtist() {
		return nowPlayingArtistName.getText();
	}

	public String getPlayerPlayPauseLabel() {
		return playerPlayPauseBtn.getAttribute("aria-label");
	}
}
