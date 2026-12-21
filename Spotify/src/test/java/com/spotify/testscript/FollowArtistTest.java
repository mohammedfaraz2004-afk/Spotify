//package com.spotify.testscript;
//
//public class FollowArtistTest {
//
//}

package com.spotify.testscript;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class FollowArtistTest extends BaseClass {
	@Test
	public void verifyFollowArtistAndAccessInLibrary() throws InterruptedException {
		String artist = "Ed Sheeran";

		plp.searchGlobally(artist);
		plp.clickTopResult();
		plp.clickFollowOrSaveButton();

		plp.filterLibraryBy("Artists");
		boolean isArtistListed = driver.findElement(By.xpath("//div[contains(@aria-label,'Your Library')]//span[text()='" + artist + "']")).isDisplayed();
		Assert.assertTrue(isArtistListed, "Followed artist not listed in Your Library!");
	}
}

