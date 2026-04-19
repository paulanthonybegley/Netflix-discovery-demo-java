package com.netflix.discovery.domain.service;

import com.netflix.discovery.domain.entity.Category;
import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.repository.ArtworkRepository;
import com.netflix.discovery.domain.repository.CategoryRepository;
import com.netflix.discovery.domain.repository.TitleRepository;
import com.netflix.discovery.domain.repository.WatchHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecommendationService {

    private final TitleRepository titleRepository;
    private final CategoryRepository categoryRepository;
    private final ArtworkRepository artworkRepository;
    private final WatchHistoryRepository watchHistoryRepository;

    public RecommendationService(TitleRepository titleRepository,
                              CategoryRepository categoryRepository,
                              ArtworkRepository artworkRepository,
                              WatchHistoryRepository watchHistoryRepository) {
        this.titleRepository = titleRepository;
        this.categoryRepository = categoryRepository;
        this.artworkRepository = artworkRepository;
        this.watchHistoryRepository = watchHistoryRepository;
    }

    public List<Title> getTrending(int limit) {
        if (limit <= 0) {
            limit = 20;
        }
        List<Title> titles = titleRepository.findTrending(limit);
        return enrichTitles(titles);
    }

    public List<Title> getTopRated(int limit) {
        if (limit <= 0) {
            limit = 20;
        }
        List<Title> titles = titleRepository.findByRating(limit);
        return enrichTitles(titles);
    }

    public List<Title> getRecommendationsForUser(Long userId, int limit) {
        if (limit <= 0) {
            limit = 20;
        }
        if (userId == null) {
            return getTopRated(limit);
        }

        List<Long> watchedTitleIds = watchHistoryRepository.findWatchedTitleIdsByUserId(userId);
        if (watchedTitleIds.isEmpty()) {
            return getTrending(limit);
        }

        List<Title> recommendations = new ArrayList<>();
        
        for (Long titleId : watchedTitleIds) {
            if (titleId == null) continue;
            Title title = titleRepository.findById(titleId);
            if (title != null) {
                List<Category> categories = categoryRepository.findByTitleId(titleId);
                if (!categories.isEmpty()) {
                    for (Category category : categories) {
                        List<Title> byCategory = titleRepository.findByCategory(category.getName(), 5);
                        for (Title t : byCategory) {
                            if (!watchedTitleIds.contains(t.getId()) && 
                                !recommendations.stream().anyMatch(r -> r.getId().equals(t.getId()))) {
                                recommendations.add(t);
                            }
                        }
                    }
                }
            }
        }

        recommendations.sort((a, b) -> Double.compare(b.getRating() != null ? b.getRating() : 0, 
                                              a.getRating() != null ? a.getRating() : 0));
        
        int size = Math.min(limit, recommendations.size());
        return enrichTitles(recommendations.subList(0, size));
    }

    public List<Title> getSimilarTitles(Long titleId, int limit) {
        if (titleId == null) {
            return List.of();
        }
        if (limit <= 0) {
            limit = 10;
        }

        Title sourceTitle = titleRepository.findById(titleId);
        if (sourceTitle == null) {
            return getTopRated(limit);
        }

        List<Category> categories = categoryRepository.findByTitleId(titleId);
        if (categories.isEmpty()) {
            return getTopRated(limit);
        }

        List<Title> similar = new ArrayList<>();
        
        for (Category category : categories) {
            List<Title> byCategory = titleRepository.findByCategory(category.getName(), limit);
            similar.addAll(byCategory);
        }

        similar.removeIf(t -> t.getId().equals(titleId));
        similar.sort((a, b) -> Double.compare(b.getRating() != null ? b.getRating() : 0, 
                                              a.getRating() != null ? a.getRating() : 0));
        
        int size = Math.min(limit, similar.size());
        return enrichTitles(similar.subList(0, size));
    }

    public List<Title> getNewReleases(int limit) {
        if (limit <= 0) {
            limit = 20;
        }
        List<Title> titles = titleRepository.findByYear(2025, limit);
        return enrichTitles(titles);
    }

    private List<Title> enrichTitles(List<Title> titles) {
        for (Title title : titles) {
            title.setCategories(categoryRepository.findByTitleId(title.getId()));
            title.setArtworks(artworkRepository.findByTitleId(title.getId()));
        }
        return titles;
    }
}