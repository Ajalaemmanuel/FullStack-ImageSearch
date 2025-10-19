package com.emmanuel.fullstackimagesearch;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ImageSearchController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/search")
    public String search(@RequestParam String query, Model model) {
        // I will call the image API here

        List<String> imageUrls = new ArrayList<>();
        imageUrls.add("https://placehold.co/300x200?text=Result+1+for+" + query.replace(" ", "+"));
        imageUrls.add("https://placehold.co/300x200?text=Result+2+for+" + query.replace(" ", "+"));
        imageUrls.add("https://placehold.co/300x200?text=Result+3+for+" + query.replace(" ", "+"));
        imageUrls.add("https://placehold.co/300x200?text=Result+4+for+" + query.replace(" ", "+"));


        model.addAttribute("imageUrls", imageUrls);
        model.addAttribute("query", query);
        return "index";
    }
}
