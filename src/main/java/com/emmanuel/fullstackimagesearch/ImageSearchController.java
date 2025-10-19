package com.emmanuel.fullstackimagesearch;

import com.emmanuel.fullstackimagesearch.dto.UnsplashSearchResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.ArrayList;
import java.util.List;

@Controller
public class ImageSearchController {

    @Autowired
    private UnsplashService unsplashService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/search")
    public String search(@RequestParam String query, Model model) {
        UnsplashSearchResponse response = unsplashService.searchPhotos(query);


                        if (response != null && response.getResults() != null) {
                        model.addAttribute("photos", response.getResults());
                    }

                model.addAttribute("query", query);
                return "index";
            }}
