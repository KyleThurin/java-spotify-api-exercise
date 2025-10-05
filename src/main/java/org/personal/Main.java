package org.personal;

import se.michaelthelin.spotify.model_objects.specification.Artist;
import se.michaelthelin.spotify.model_objects.specification.Track;
import org.personal.services.DadJokeService;
import org.personal.services.SpotifyService;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Want to hear a joke?");

        DadJokeService jokeService = new DadJokeService();

        System.out.println(jokeService.getDadJoke());
        System.out.println("Welcome to YOUR music app - let's find some music!");

        Scanner userInput = new Scanner(System.in);

        System.out.print("Please enter the artist's name you want to find: ");
        String artistName               = userInput.nextLine();
        SpotifyService spotifyService   = new SpotifyService();
        Artist artist                   = spotifyService.getArtist(artistName);
        Track[] tracks                  = spotifyService.getArtistTracks(artist.getId());

        System.out.println(artist);
        System.out.println(artist.getId() + " - " + artistName);
        System.out.println(tracks[0].getAlbum().getName());
    }
}