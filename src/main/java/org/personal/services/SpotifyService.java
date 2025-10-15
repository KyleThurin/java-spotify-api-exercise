package org.personal.services;

import se.michaelthelin.spotify.requests.authorization.client_credentials.ClientCredentialsRequest;
import se.michaelthelin.spotify.requests.data.search.simplified.SearchArtistsRequest;
import se.michaelthelin.spotify.requests.data.artists.GetArtistsTopTracksRequest;
import se.michaelthelin.spotify.model_objects.credentials.ClientCredentials;
import se.michaelthelin.spotify.model_objects.specification.Artist;
import se.michaelthelin.spotify.model_objects.specification.Paging;
import se.michaelthelin.spotify.exceptions.SpotifyWebApiException;
import se.michaelthelin.spotify.model_objects.specification.Track;
import org.apache.hc.core5.http.ParseException;
import com.neovisionaries.i18n.CountryCode;
import se.michaelthelin.spotify.SpotifyApi;
import java.io.IOException;
import java.net.URI;

public class SpotifyService {

    //Declares and initializes private, final constant Strings
    //private final String API_URL        = "https://api.spotify.com/v1/";
    private final String CLIENT_ID      = "d74f114b7af6484eab653821661a7ba9";
    private final String CLIENT_SECRET  = "18ac60ca20c045558b37609a0456408c";

    //Declares and initializes a private instance variable
    //TODO: Should I make 'spotifyApi' final?
    private SpotifyApi spotifyApi = new SpotifyApi.Builder()
            .setClientId(CLIENT_ID)                                     //Sets the application's Client ID
            .setClientSecret(CLIENT_SECRET)                             //Sets the application's Client Secret
            .setRedirectUri(URI.create("http://localhost:9000/login"))  //Sets the redirect URI
            .build();

    //Instance variable for the Client Credentials authorization request object
    //  - Creates and builds a request object to fetch an access token using the Client Credentials
    private final ClientCredentialsRequest CLIENT_CREDENTIAL_REQUEST = spotifyApi.clientCredentials().build();

    //A constructor for the 'SpotifyService' class
    public SpotifyService() {
        try {
            //Declares a local 'credentials' variable to hold the response from the request
            ClientCredentials credentials = CLIENT_CREDENTIAL_REQUEST.execute();
            //Takes the access token from 'credentials' and sets it on the 'spotifyApi' instance for all subsequent API calls.
            spotifyApi.setAccessToken(credentials.getAccessToken());

        //Catches network error, JSON parsing error, or API specific error exceptions that could be thrown
        } catch (IOException | ParseException | SpotifyWebApiException e) {
            System.out.println("Error getting client credentials");
            System.exit(1); // end the program gracefully
        }
    }

    //Public method that takes an artist's name (String) and returns an 'Artist' object
    public Artist getArtist(String artistName) {
        //Prints 'artistName' to the console (for debugging/logging).
        System.out.println(artistName);
        //Declares a local variable to start a search for 'artistName' and builds the request object
        SearchArtistsRequest searchArtistsRequest = spotifyApi.searchArtists(artistName).build();

        try {
            // Executes the search request and stores the paginated result in 'artistPaging'
            final Paging<Artist> artistPaging = searchArtistsRequest.execute();
            // Extracts the *first* artist (the most relevant one) from the 'artistPaging' array of artists
            return artistPaging.getItems()[0];

        } catch (IOException | ParseException | SpotifyWebApiException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    // Public method that takes an artist's ID (String) and returns an array of 'Track' objects (top tracks).
    public Track[] getArtistTracks(String artistId) {

        //A local variable for requesting an artist's top tracks, using 'artistId' and limits the results to the US
        GetArtistsTopTracksRequest getArtistsTopTracksRequest = spotifyApi
                .getArtistsTopTracks(artistId, CountryCode.US)
                .build();

        try {
            //Executes the top tracks request and stores the resulting array of 'Track' objects
            final Track[] tracks = getArtistsTopTracksRequest.execute();
            //Prints the number of tracks returned to the console
            System.out.println("Length: " + tracks.length);
            return tracks;

        } catch (IOException | SpotifyWebApiException | ParseException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }
}
