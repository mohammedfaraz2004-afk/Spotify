//package com.spotify.testscript;
//
//public class RemoveSongFromLikedKeepInAlbumTest {
//
//}

package com.spotify.testscript;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class RemoveSongFromLikedKeepInAlbumTest extends BaseClass {
	@Test
	public void verifyRemoveFromLikedWithoutDeletingFromAlbum() throws InterruptedException {
		String album = "Divide";
		String song = "Shape of You";

		// Open original album and add song to Liked Songs
		plp.searchGlobally(album);
		plp.clickTopResult();
		plp.toggleLikeOnTrack(song);

		// Open Liked Songs and remove it
		plp.openLibraryItem("Liked Songs");
		plp.toggleLikeOnTrack(song);
		Assert.assertFalse(plp.isSongInTracklist(song), "Song was not removed from Liked Songs!");

		// Verify it remains in original album
		plp.searchGlobally(album);
		plp.clickTopResult();
		Assert.assertTrue(plp.isSongInTracklist(song), "Song missing from original album!");
	}
}

