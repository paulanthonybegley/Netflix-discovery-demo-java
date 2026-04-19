package com.netflix.discovery.api.resolver;

import com.netflix.discovery.domain.entity.Artwork;
import com.netflix.discovery.domain.entity.Category;
import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.repository.ArtworkRepository;
import com.netflix.discovery.domain.repository.CategoryRepository;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class TitleResolver {

    private final CategoryRepository categoryRepository;
    private final ArtworkRepository artworkRepository;

    public TitleResolver(CategoryRepository categoryRepository, 
                         ArtworkRepository artworkRepository) {
        this.categoryRepository = categoryRepository;
        this.artworkRepository = artworkRepository;
    }

    @SchemaMapping(typeName = "Title", field = "categories")
    public List<Category> getCategories(Title title) {
        if (title == null || title.getId() == null) {
            return List.of();
        }
        if (title.getCategories() != null) {
            return title.getCategories();
        }
        return categoryRepository.findByTitleId(title.getId());
    }

    @SchemaMapping(typeName = "Title", field = "artworks")
    public List<Artwork> getArtworks(Title title, String type) {
        if (title == null || title.getId() == null) {
            return List.of();
        }
        if (title.getArtworks() != null && (type == null || type.isEmpty())) {
            return title.getArtworks();
        }
        if (type != null && !type.isEmpty()) {
            return artworkRepository.findByTitleIdAndType(title.getId(), type);
        }
        return artworkRepository.findByTitleId(title.getId());
    }
}