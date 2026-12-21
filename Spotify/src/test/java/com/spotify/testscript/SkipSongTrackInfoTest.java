//package com.spotify.testscript;
//
//public class SkipSongTrackInfoTest {
//
//}

package com.spotify.testscript;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class SkipSongTrackInfoTest extends BaseClass {
	@Test
	public void verifyTrackInfoUpdatesOnSkip() throws InterruptedException {
		String playlist = "Automation Playlist";

		plp.openLibraryItem(playlist);
		plp.playFirstTrackInTracklist();

		String firstTitle = plp.getNowPlayingSongTitle();
		plp.clickNextSong();
		String nextTitle = plp.getNowPlayingSongTitle();

		Assert.assertNotEquals(nextTitle, firstTitle, "Track title did not update after clicking Next!");
		Assert.assertFalse(plp.getNowPlayingArtist().isEmpty(), "Artist info missing!");
	}
}
