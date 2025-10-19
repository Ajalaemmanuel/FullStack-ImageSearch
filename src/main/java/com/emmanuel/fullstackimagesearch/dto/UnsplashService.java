package com.emmanuel.fullstackimagesearch.dto;


import com.emmanuel.fullstackimagesearch.dto.UnsplashSearchResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UnsplashService {

    // Inject the API key from application.properties
    @Value("${unsplash.api.access-key}")
    private String accessKey;

    private final RestTemplate restTemplate;

    public UnsplashService() {
        this.restTemplate = new RestTemplate();
    }

    public UnsplashSearchResponse searchPhotos(String query) {
        if (accessKey == null || accessKey.equals("LzyLVgZJePEHzOeup55dYIMlE3vBIHSyZ15WiVGvOdg")) {
            System.err.println("Unsplash API key is not configured. Please set it in application.properties.");
            return new UnsplashSearchResponse(); // Return an empty response
        }

        String url = "https://api.unsplash.com/search/photos?query=" + query + "&client_id=" + accessKey + "&per_page=12";

        try {
            // Make the GET request to the Unsplash API and map the response
            return restTemplate.getForObject(url, UnsplashSearchResponse.class);
        } catch (Exception e) {
            System.err.println("Error calling Unsplash API: " + e.getMessage());
            return new UnsplashSearchResponse(); // Return an empty response on error
        }
    }
}
