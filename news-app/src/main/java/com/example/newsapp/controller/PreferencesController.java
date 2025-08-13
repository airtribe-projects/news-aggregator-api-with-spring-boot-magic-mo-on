package com.example.newsapp.controller;

import com.example.newsapp.dto.AuthDtos.PreferencesRequest;
import com.example.newsapp.dto.AuthDtos.PreferencesResponse;
import com.example.newsapp.service.PreferencesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/preferences")
public class PreferencesController {
    @Autowired private PreferencesService prefsService;

    private String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }

    @GetMapping
    public ResponseEntity<PreferencesResponse> get() {
        List<String> prefs = prefsService.getPreferences(currentUsername());
        return ResponseEntity.ok(new PreferencesResponse(prefs));
    }

    @PutMapping
    public ResponseEntity<Void> update(@Valid @RequestBody PreferencesRequest req) {
        prefsService.updatePreferences(currentUsername(), req.categories());
        return ResponseEntity.noContent().build();
    }
}
