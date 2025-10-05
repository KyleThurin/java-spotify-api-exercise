package org.personal.services;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;

public class DadJokeService {

    private RestTemplate restTemplate   = new RestTemplate();           //Indexes a REST template
    private final String API_URL        = "https://icanhazdadjoke.com"; //Indexes the string for the website

    public String getDadJoke(){
        HttpHeaders httpHeaders = new HttpHeaders();                    //Creates an 'HttpHeaders' instance
        httpHeaders.add("Accept", "text/plain");  //Returns the joke as plane text

        //Creates 'HttpEntity' that bundles the request body (which is null,as it's a GET request) and the HTTP headers
        HttpEntity <String> entity          = new HttpEntity<>(httpHeaders);

        //Executes an HTTP request using the 'restTemplate' (encapsulating the response data and status in 'response')
        ResponseEntity <String> response    = restTemplate.exchange(API_URL,
                HttpMethod.GET, //Specifies the HTTP method as GET (to retrieve data)
                entity,         //Passes the 'HttpEntity' containing the request headers
                String.class);  //Specifies that the response body should be mapped to a String

        return response.getBody();

    }
}

