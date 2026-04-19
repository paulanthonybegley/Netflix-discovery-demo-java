package com.netflix.discovery.api.resolver;

import com.netflix.discovery.domain.entity.Artwork;
import com.netflix.discovery.domain.entity.Category;
import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.service.MediaService;
import com.netflix.discovery.domain.service.RecommendationService;
import com.netflix.discovery.domain.service.SearchService;
import com.netflix.discovery.domain.service.UserPreferenceService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class DiscoveryQueryResolver {

    private final SearchService searchService;
    private final RecommendationService recommendationService;
    private final UserPreferenceService userPreferenceService;
    private final MediaService mediaService;

    public DiscoveryQueryResolver(SearchService searchService,
                                RecommendationService recommendationService,
                                UserPreferenceService userPreferenceService,
                                MediaService mediaService) {
        this.searchService = searchService;
        this.recommendationService = recommendationService;
        this.userPreferenceService = userPreferenceService;
        this.mediaService = mediaService;
    }

    @QueryMapping
    public List<Title> searchTitles(@Argument String query, @Argument Integer limit) {
        return searchService.search(query, limit != null ? limit : 20);
    }

    @QueryMapping
    public List<Title> browseByCategory(@Argument String category, @Argument Integer limit) {
        return searchService.searchByCategory(category, limit != null ? limit : 20);
    }

    @QueryMapping
    public Title getTitle(@Argument Long id) {
        return searchService.getTitleById(id);
    }

    @QueryMapping
    public List<Title> getTrending(@Argument Integer limit) {
        return recommendationService.getTrending(limit != null ? limit : 20);
    }

    @QueryMapping
    public List<Title> getTopRated(@Argument Integer limit) {
        return recommendationService.getTopRated(limit != null ? limit : 20);
    }

    @QueryMapping
    public List<Title> getRecommendations(@Argument Long userId, @Argument Integer limit) {
        return recommendationService.getRecommendationsForUser(userId, limit != null ? limit : 20);
    }

    @QueryMapping
    public List<Title> getSimilarTitles(@Argument Long titleId, @Argument Integer limit) {
        return recommendationService.getSimilarTitles(titleId, limit != null ? limit : 10);
    }

    @QueryMapping
    public List<Title> getNewReleases(@Argument Integer limit) {
        return recommendationService.getNewReleases(limit != null ? limit : 20);
    }

    @QueryMapping
    public List<Title> getWatchHistory(@Argument Long userId) {
        return userPreferenceService.getWatchHistory(userId);
    }

    @QueryMapping
    public List<Title> getMyList(@Argument Long userId) {
        return userPreferenceService.getMyList(userId);
    }

    @QueryMapping
    public List<Title> getContinueWatching(@Argument Long userId, @Argument Integer limit) {
        return userPreferenceService.getContinueWatching(userId, limit != null ? limit : 10);
    }
}