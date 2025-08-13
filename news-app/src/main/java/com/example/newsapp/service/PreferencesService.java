package com.example.newsapp.service;

import com.example.newsapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

@Service
public class PreferencesService {
    @Autowired private UserRepository userRepository;

    public List<String> getPreferences(String username) {
        return userRepository.findByUsername(username)
                .map(u -> toList(u.getPreferences()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public void updatePreferences(String username, List<String> categories) {
        userRepository.findByUsername(username).ifPresentOrElse(u -> {
            u.setPreferences(String.join(",", categories));
            userRepository.save(u);
        }, () -> { throw new ResponseStatusException(HttpStatus.NOT_FOUND);});
    }

    private List<String> toList(String csv) {
        if (csv == null || csv.isBlank()) return List.of();
        return Arrays.stream(csv.split(",")).map(String::trim).toList();
    }
}
