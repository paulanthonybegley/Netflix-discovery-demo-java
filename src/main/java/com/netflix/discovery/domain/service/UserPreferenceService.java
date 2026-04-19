package com.netflix.discovery.domain.service;

import com.netflix.discovery.domain.entity.Artwork;
import com.netflix.discovery.domain.entity.Category;
import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.entity.UserList;
import com.netflix.discovery.domain.entity.WatchHistory;
import com.netflix.discovery.domain.repository.ArtworkRepository;
import com.netflix.discovery.domain.repository.CategoryRepository;
import com.netflix.discovery.domain.repository.TitleRepository;
import com.netflix.discovery.domain.repository.UserListRepository;
import com.netflix.discovery.domain.repository.WatchHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserPreferenceService {

    private final TitleRepository titleRepository;
    private final CategoryRepository categoryRepository;
    private final ArtworkRepository artworkRepository;
    private final WatchHistoryRepository watchHistoryRepository;
    private final UserListRepository userListRepository;

    public UserPreferenceService(TitleRepository titleRepository,
                                 CategoryRepository categoryRepository,
                                 ArtworkRepository artworkRepository,
                                 WatchHistoryRepository watchHistoryRepository,
                                 UserListRepository userListRepository) {
        this.titleRepository = titleRepository;
        this.categoryRepository = categoryRepository;
        this.artworkRepository = artworkRepository;
        this.watchHistoryRepository = watchHistoryRepository;
        this.userListRepository = userListRepository;
    }

    public List<Title> getWatchHistory(Long userId) {
        if (userId == null) {
            return List.of();
        }
        List<Long> titleIds = watchHistoryRepository.findWatchedTitleIdsByUserId(userId);
        return titleIds.stream()
            .map(id -> {
                Title t = titleRepository.findById(id);
                if (t != null) {
                    t.setCategories(categoryRepository.findByTitleId(id));
                    t.setArtworks(artworkRepository.findByTitleId(id));
                }
                return t;
            })
            .filter(t -> t != null)
            .collect(Collectors.toList());
    }

    public List<Title> getMyList(Long userId) {
        if (userId == null) {
            return List.of();
        }
        List<UserList> userLists = userListRepository.findByUserIdAndListType(userId, "my_list");
        return userLists.stream()
            .map(ul -> {
                Title t = titleRepository.findById(ul.getTitleId());
                if (t != null) {
                    t.setCategories(categoryRepository.findByTitleId(t.getId()));
                    t.setArtworks(artworkRepository.findByTitleId(t.getId()));
                }
                return t;
            })
            .filter(t -> t != null)
            .collect(Collectors.toList());
    }

    public List<Title> getContinueWatching(Long userId, int limit) {
        if (userId == null) {
            return List.of();
        }
        if (limit <= 0) {
            limit = 10;
        }
        
        List<WatchHistory> history = watchHistoryRepository.findByUserId(userId);
        return history.stream()
            .filter(wh -> !wh.isCompleted() && wh.getProgressSeconds() > 0)
            .limit(limit)
            .map(wh -> {
                Title t = titleRepository.findById(wh.getTitleId());
                if (t != null) {
                    t.setCategories(categoryRepository.findByTitleId(t.getId()));
                    t.setArtworks(artworkRepository.findByTitleId(t.getId()));
                }
                return t;
            })
            .filter(t -> t != null)
            .collect(Collectors.toList());
    }

    public void addToMyList(Long userId, Long titleId) {
        if (userId == null || titleId == null) {
            return;
        }
        if (!userListRepository.exists(userId, titleId, "my_list")) {
            UserList ul = new UserList(null, userId, titleId, "my_list");
            userListRepository.save(ul);
        }
    }

    public void removeFromMyList(Long userId, Long titleId) {
        if (userId == null || titleId == null) {
            return;
        }
        userListRepository.delete(userId, titleId, "my_list");
    }

    public void updateWatchProgress(Long userId, Long titleId, int progressSeconds) {
        if (userId == null || titleId == null || progressSeconds < 0) {
            return;
        }
        
        List<WatchHistory> history = watchHistoryRepository.findByUserId(userId);
        WatchHistory existing = history.stream()
            .filter(wh -> wh.getTitleId().equals(titleId))
            .findFirst()
            .orElse(null);

        if (existing != null) {
            existing.setProgressSeconds(progressSeconds);
            watchHistoryRepository.save(existing);
        } else {
            WatchHistory wh = new WatchHistory(null, userId, titleId, progressSeconds, false);
            watchHistoryRepository.save(wh);
        }
    }

    public void markAsCompleted(Long userId, Long titleId) {
        if (userId == null || titleId == null) {
            return;
        }
        
        List<WatchHistory> history = watchHistoryRepository.findByUserId(userId);
        WatchHistory existing = history.stream()
            .filter(wh -> wh.getTitleId().equals(titleId))
            .findFirst()
            .orElse(null);

        if (existing != null) {
            existing.setCompleted(true);
            watchHistoryRepository.save(existing);
        } else {
            WatchHistory wh = new WatchHistory(null, userId, titleId, 0, true);
            watchHistoryRepository.save(wh);
        }
    }
}