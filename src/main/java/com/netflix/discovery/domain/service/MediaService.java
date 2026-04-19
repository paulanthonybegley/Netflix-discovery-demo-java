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
public class MediaService {

    private final TitleRepository titleRepository;
    private final CategoryRepository categoryRepository;
    private final ArtworkRepository artworkRepository;

    public MediaService(TitleRepository titleRepository,
                       CategoryRepository categoryRepository,
                       ArtworkRepository artworkRepository) {
        this.titleRepository = titleRepository;
        this.categoryRepository = categoryRepository;
        this.artworkRepository = artworkRepository;
    }

    public Title getTitleDetails(Long id) {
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

    public List<Artwork> getArtworkForTitle(Long titleId) {
        if (titleId == null) {
            return List.of();
        }
        return artworkRepository.findByTitleId(titleId);
    }

    public List<Artwork> getArtworkForTitleByType(Long titleId, String type) {
        if (titleId == null || type == null) {
            return getArtworkForTitle(titleId);
        }
        return artworkRepository.findByTitleIdAndType(titleId, type);
    }

    public List<Category> getCategoriesForTitle(Long titleId) {
        if (titleId == null) {
            return List.of();
        }
        return categoryRepository.findByTitleId(titleId);
    }

    public void createTitle(Title title) {
        if (title == null || title.getTitle() == null) {
            return;
        }
        titleRepository.save(title);
    }

    public void updateTitle(Title title) {
        if (title == null || title.getId() == null) {
            return;
        }
        titleRepository.save(title);
    }

    public void deleteTitle(Long id) {
        if (id == null) {
            return;
        }
        titleRepository.deleteById(id);
    }

    public void addCategoryToTitle(Long titleId, String categoryName) {
        if (titleId == null || categoryName == null) {
            return;
        }
        
        Category category = categoryRepository.findByName(categoryName);
        if (category != null) {
            categoryRepository.addTitleCategory(titleId, category.getId());
        }
    }
}