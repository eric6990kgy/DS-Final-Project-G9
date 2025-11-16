package com.example.demo.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleSearchService {

    private final RestTemplate restTemplate;

    @Value("${google.cse.enabled:false}")
    private boolean enabled;

    @Value("${google.cse.apiKey:}")
    private String apiKey;

    @Value("${google.cse.cx:}")
    private String cx;

    public GoogleSearchService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, String> search(String query) {
        Map<String, String> results = new LinkedHashMap<>();

        if (!enabled || apiKey == null || apiKey.isEmpty() || cx == null || cx.isEmpty()) {
            return results;
        }

        try {
            String q = URLEncoder.encode(query, StandardCharsets.UTF_8.name());
            String url = "https://www.googleapis.com/customsearch/v1?key=" + apiKey + "&cx=" + cx + "&num=10&q=" + q;

            Map<String, Object> body = restTemplate.getForObject(url, Map.class);
            if (body == null) return results;

            Object itemsObj = body.get("items");
            if (itemsObj instanceof List) {
                List<?> items = (List<?>) itemsObj;
                for (Object itemObj : items) {
                    if (itemObj instanceof Map) {
                        Map<String, Object> item = (Map<String, Object>) itemObj;
                        Object titleObj = item.get("title");
                        Object linkObj = item.get("link");
                        String title = titleObj == null ? null : titleObj.toString();
                        String link = linkObj == null ? null : linkObj.toString();
                        if (title != null && !title.isEmpty() && link != null && !link.isEmpty()) {
                            results.put(title, link);
                        }
                    }
                }
            }

        } catch (Exception e) {
            // swallow and return what we have; in real app log this
        }

        return results;
    }

}
