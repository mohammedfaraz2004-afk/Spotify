//package com.spotify.testscript;
//
//public class AddSongToLikedTest {
//
//}

package com.spotify.testscript;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class AddSongToLikedTest extends BaseClass {
	@Test
	public void verifyAddSongToLikedSongs() throws InterruptedException {
		String song = "Shape of You";
		plp.searchGlobally(song);
		plp.likeFirstSearchResultSong();
		plp.openLibraryItem("Liked Songs");
		Assert.assertTrue(plp.isSongInTracklist(song), "Song not listed in Liked Songs!");
	}
}
