package com.example.demo.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.GoogleSearchService;

@Controller
public class SearchController {

    private final GoogleSearchService googleSearchService;

    public SearchController(GoogleSearchService googleSearchService) {
        this.googleSearchService = googleSearchService;
    }

    @GetMapping({"/", "/search"})
    public String search(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("query", q == null ? "" : q);

        if (q != null && !q.isBlank()) {
            Map<String, String> results = googleSearchService.search(q);
            model.addAttribute("results", results);
        }

        return "search";
    }

}
