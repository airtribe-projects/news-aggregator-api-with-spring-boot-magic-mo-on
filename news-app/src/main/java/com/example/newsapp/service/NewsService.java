package com.example.newsapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NewsService {
    private final WebClient webClient;

    @Value("${newsapi.key:}")
    private String apiKey;

    public NewsService(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://newsapi.org/v2").build();
    }

    public Mono<List<Map<String,Object>>> fetchNewsByCategories(List<String> categories) {
        if (categories == null || categories.isEmpty()) return Mono.just(List.of());

        List<Mono<List<Map<String,Object>>>> monos = categories.stream().map(cat ->
            webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/top-headlines")
                    .queryParam("category", cat)
                    .queryParam("language", "en")
                    .queryParam("pageSize", 5)
                    .build())
                .header("X-Api-Key", apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String,Object>>(){})
                .map(resp -> (List<Map<String,Object>>) resp.getOrDefault("articles", List.of()))
                .onErrorReturn(List.of())
        ).collect(Collectors.toList());

        return Mono.zip(monos, arr -> {
            return List.of(arr).stream().flatMap(a -> ((List<Map<String,Object>>)a).stream()).collect(Collectors.toList());
        });
    }
}
