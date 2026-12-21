//package com.spotify.testscript;
//
//public class CreatePlaylistAddSongsTest {
//
//}

package com.spotify.testscript;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class CreatePlaylistAddSongsTest extends BaseClass {
	@Test
	public void verifyPlaylistCreationAndPlayback() throws InterruptedException {
		String playlist = "Automation Playlist";
		String[] songs = {"Shape of You", "Perfect", "Castle on the Hill"};

		plp.createAndNamePlaylist(playlist);
		for (String song : songs) {
			plp.addSongViaPlaylistInlineSearch(song);
			Assert.assertTrue(plp.isSongInTracklist(song), song + " was not added!");
		}
		plp.playFirstTrackInTracklist();
		Assert.assertEquals(plp.getPlayerPlayPauseLabel(), "Pause", "Song did not play!");
	}
}

