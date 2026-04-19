package com.netflix.discovery.api;

import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.service.MediaService;
import com.netflix.discovery.domain.service.RecommendationService;
import com.netflix.discovery.domain.service.SearchService;
import com.netflix.discovery.domain.service.UserPreferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DiscoveryRestController {

    private final SearchService searchService;
    private final RecommendationService recommendationService;
    private final UserPreferenceService userPreferenceService;
    private final MediaService mediaService;

    public DiscoveryRestController(SearchService searchService,
                                   RecommendationService recommendationService,
                                   UserPreferenceService userPreferenceService,
                                   MediaService mediaService) {
        this.searchService = searchService;
        this.recommendationService = recommendationService;
        this.userPreferenceService = userPreferenceService;
        this.mediaService = mediaService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<Title>> search(@RequestParam String q, @RequestParam(defaultValue = "20") int limit) {
        return ResponseEntity.ok(searchService.search(q, limit));
    }

    @GetMapping("/trending")
    public ResponseEntity<List<Title>> trending(@RequestParam(defaultValue = "20") int limit) {
        return ResponseEntity.ok(recommendationService.getTrending(limit));
    }

    @GetMapping("/top-rated")
    public ResponseEntity<List<Title>> topRated(@RequestParam(defaultValue = "20") int limit) {
        return ResponseEntity.ok(recommendationService.getTopRated(limit));
    }

    @GetMapping("/titles/{id}")
    public ResponseEntity<Title> getTitle(@PathVariable Long id) {
        return ResponseEntity.ok(searchService.getTitleById(id));
    }

    @GetMapping("/user/{userId}/history")
    public ResponseEntity<List<Title>> watchHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(userPreferenceService.getWatchHistory(userId));
    }

    @GetMapping("/user/{userId}/mylist")
    public ResponseEntity<List<Title>> myList(@PathVariable Long userId) {
        return ResponseEntity.ok(userPreferenceService.getMyList(userId));
    }

    @PostMapping("/user/{userId}/mylist/{titleId}")
    public ResponseEntity<Map<String, Boolean>> addToMyList(@PathVariable Long userId, @PathVariable Long titleId) {
        userPreferenceService.addToMyList(userId, titleId);
        return ResponseEntity.ok(Map.of("success", true));
    }

    @DeleteMapping("/user/{userId}/mylist/{titleId}")
    public ResponseEntity<Map<String, Boolean>> removeFromMyList(@PathVariable Long userId, @PathVariable Long titleId) {
        userPreferenceService.removeFromMyList(userId, titleId);
        return ResponseEntity.ok(Map.of("success", true));
    }

    @PostMapping("/user/{userId}/progress/{titleId}")
    public ResponseEntity<Map<String, Boolean>> updateProgress(@PathVariable Long userId, @PathVariable Long titleId, 
                                                          @RequestParam int progressSeconds) {
        userPreferenceService.updateWatchProgress(userId, titleId, progressSeconds);
        return ResponseEntity.ok(Map.of("success", true));
    }
}