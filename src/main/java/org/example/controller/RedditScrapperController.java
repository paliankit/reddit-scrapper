package org.example.controller;

import org.example.model.RedditResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RedditScrapperController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/")
    public ResponseEntity<RedditResponse> getData(){
        ResponseEntity<RedditResponse> redditResponse=restTemplate.getForEntity("https://www.reddit.com/r/developersIndia/.json", RedditResponse.class);
        System.out.println(redditResponse.getBody().toString());
        return redditResponse;
    }

}
