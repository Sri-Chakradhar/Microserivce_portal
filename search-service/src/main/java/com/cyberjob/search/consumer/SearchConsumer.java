package com.cyberjob.search.consumer;

import org.springframework.stereotype.Component;

import com.cyberjob.search.service.SearchService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SearchConsumer {
    
    public final SearchService searchService;

    public void consumeMessage(String payload) {
        System.out.println("Consuming message: " + payload);
        searchService.SearchRequest(payload);
    }
}
