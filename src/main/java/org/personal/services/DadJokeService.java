package org.personal.services;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;

public class DadJokeService {

    private RestTemplate restTemplate   = new RestTemplate(); //Indexes a REST template
    // TODO: Should I make 'restTemplate' final?

    //private final String API_URL        = "https://icanhazdadjoke.com"; //Indexes the string for the website
    //UPDATE: Converted to local variable in 'getDadJoke' method below

    public String getDadJoke(){
        HttpHeaders httpHeaders = new HttpHeaders();                    //Creates an 'HttpHeaders' instance
        httpHeaders.add("Accept", "text/plain");  //Returns the joke as plane text

        String API_URL                      = "https://icanhazdadjoke.com"; //Indexes the string for the website
        HttpEntity <String> entity          = new HttpEntity<>(httpHeaders);//Bundles the request body and the HTTP headers
        // 'request body': A GET request, so it equals 'null'


        //Executes an HTTP request using the 'restTemplate' (encapsulating the response data and status in 'response')
        ResponseEntity <String> response    = restTemplate.exchange(API_URL,
                HttpMethod.GET, //Specifies the HTTP method as GET (to retrieve data)
                entity,         //Passes the 'HttpEntity' containing the request headers
                String.class);  //Specifies that the response body should be mapped to a String

        return response.getBody();

    }
}

