package com.netflix.discovery.domain.service;

import com.netflix.discovery.domain.entity.Artwork;
import com.netflix.discovery.domain.entity.Category;
import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.repository.ArtworkRepository;
import com.netflix.discovery.domain.repository.CategoryRepository;
import com.netflix.discovery.domain.repository.TitleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    private final TitleRepository titleRepository;
    private final CategoryRepository categoryRepository;
    private final ArtworkRepository artworkRepository;

    public SearchService(TitleRepository titleRepository, 
                         CategoryRepository categoryRepository,
                         ArtworkRepository artworkRepository) {
        this.titleRepository = titleRepository;
        this.categoryRepository = categoryRepository;
        this.artworkRepository = artworkRepository;
    }

    public List<Title> search(String query, int limit) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        if (limit <= 0) {
            limit = 20;
        }
        return titleRepository.search(query.trim(), limit);
    }

    public List<Title> searchByCategory(String categoryName, int limit) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            return List.of();
        }
        if (limit <= 0) {
            limit = 20;
        }
        return titleRepository.findByCategory(categoryName.trim(), limit);
    }

    public Title getTitleById(Long id) {
        if (id == null) {
            return null;
        }
        Title title = titleRepository.findById(id);
        if (title != null) {
            title.setCategories(categoryRepository.findByTitleId(id));
            title.setArtworks(artworkRepository.findByTitleId(id));
        }
        return title;
    }

    public List<Title> getAllTitles() {
        return titleRepository.findAll();
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}