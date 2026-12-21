//package com.spotify.testscript;
//
//public class AddSongToQueueTest {
//
//}

package com.spotify.testscript;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class AddSongToQueueTest extends BaseClass {
	@Test
	public void verifyAddSongToQueueFromPlaylist() throws InterruptedException {
		String playlist = "Automation Playlist";
		String songA = "Shape of You";
		String songB = "Perfect";

		plp.openLibraryItem(playlist);
		plp.playSongInTracklist(songA);
		plp.addSongToQueueFromTracklist(songB);

		plp.openPlaybackQueue();
		boolean isSongBInQueue = driver.findElement(By.xpath("//div[@aria-label='Queue']//div[text()='" + songB + "']")).isDisplayed();
		Assert.assertTrue(isSongBInQueue, "Song B not found in playback queue!");
	}
}
