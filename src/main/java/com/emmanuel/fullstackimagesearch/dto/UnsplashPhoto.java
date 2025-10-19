package com.emmanuel.fullstackimagesearch.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// This class represents a single photo object in the Unsplash API response.
@JsonIgnoreProperties(ignoreUnknown = true)
public class UnsplashPhoto {

    private String id;
    private String alt_description;
    private UnsplashUrls urls;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlt_description() {
        return alt_description;
    }

    public void setAlt_description(String alt_description) {
        this.alt_description = alt_description;
    }

    public UnsplashUrls getUrls() {
        return urls;
    }

    public void setUrls(UnsplashUrls urls) {
        this.urls = urls;
    }
}
