package com.emmanuel.fullstackimagesearch.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
public class UnsplashSearchResponse {

    private List<UnsplashPhoto> results;

    public List<UnsplashPhoto> getResults() {
        return results;
    }

    public void setResults(List<UnsplashPhoto> results) {
        this.results = results;
    }
}
