//package com.spotify.testscript;
//
//public class SaveAlbumAndPlayTrackTest {
//
//}

package com.spotify.testscript;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.spotify.generics.BaseClass;

@Listeners(com.spotify.generics.ListenerImplementation.class)
public class SaveAlbumAndPlayTrackTest extends BaseClass {
	@Test
	public void verifySaveAlbumToLibraryAndPlayTrack() throws InterruptedException {
		String album = "Divide";

		plp.searchGlobally(album);
		plp.clickTopResult();
		plp.clickFollowOrSaveButton();

		plp.filterLibraryBy("Albums");
		plp.openLibraryItem(album);
		plp.playFirstTrackInTracklist();
		Assert.assertEquals(plp.getPlayerPlayPauseLabel(), "Pause", "Album track failed to play!");
	}
}

