package com.cyberjob.search.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface SearchService {
    public List<String> SearchRequest(String query);
}
