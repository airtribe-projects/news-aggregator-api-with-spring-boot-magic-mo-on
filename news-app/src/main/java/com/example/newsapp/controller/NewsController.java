package com.example.newsapp.controller;

import com.example.newsapp.service.NewsService;
import com.example.newsapp.service.PreferencesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/news")
public class NewsController {
    @Autowired private NewsService newsService;
    @Autowired private PreferencesService prefsService;

    @GetMapping
    public Mono<ResponseEntity<List<Map<String,Object>>>> getNews() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<String> prefs = prefsService.getPreferences(username);
        return newsService.fetchNewsByCategories(prefs).map(ResponseEntity::ok);
    }
}
