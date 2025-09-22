package com.cyberjob.search.producer;

import org.springframework.stereotype.Service;

import com.cyberjob.search.service.SearchService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchProducer {
    
    public final SearchService searchService;
    
}
