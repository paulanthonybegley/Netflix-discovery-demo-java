package com.netflix.discovery.api.resolver;

import com.netflix.discovery.domain.service.UserPreferenceService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class DiscoveryMutationResolver {

    private final UserPreferenceService userPreferenceService;

    public DiscoveryMutationResolver(UserPreferenceService userPreferenceService) {
        this.userPreferenceService = userPreferenceService;
    }

    @MutationMapping
    public Boolean addToMyList(@Argument Long userId, @Argument Long titleId) {
        userPreferenceService.addToMyList(userId, titleId);
        return true;
    }

    @MutationMapping
    public Boolean removeFromMyList(@Argument Long userId, @Argument Long titleId) {
        userPreferenceService.removeFromMyList(userId, titleId);
        return true;
    }

    @MutationMapping
    public Boolean updateWatchProgress(@Argument Long userId, @Argument Long titleId, 
                                      @Argument Integer progressSeconds) {
        userPreferenceService.updateWatchProgress(userId, titleId, progressSeconds);
        return true;
    }

    @MutationMapping
    public Boolean markAsCompleted(@Argument Long userId, @Argument Long titleId) {
        userPreferenceService.markAsCompleted(userId, titleId);
        return true;
    }
}