package com.spotify.testscript;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.spotify.generics.BaseClass;


@Listeners(com.spotify.generics.ListenerImplementation.class)
public class LikeSong extends BaseClass
{
@Test
public void likeSong()
{
	
	
	plp.searchSong("Tere liye");
	plp.addSongToPlaylist();
	String verifyMsg=plp.verifySongLiked();
	System.out.println(verifyMsg);
}
}