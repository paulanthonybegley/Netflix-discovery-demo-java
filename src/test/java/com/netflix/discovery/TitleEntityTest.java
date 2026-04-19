package com.netflix.discovery;

import com.netflix.discovery.domain.entity.Title;
import com.netflix.discovery.domain.entity.Category;
import com.netflix.discovery.domain.entity.Artwork;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TitleEntityTest {

    @Test
    void title_withValidData_createsTitle() {
        Title title = new Title(1L, "show", "Stranger Things", "A boy vanishes", 2016, 8.7);
        
        assertEquals(1L, title.getId());
        assertEquals("show", title.getType());
        assertEquals("Stranger Things", title.getTitle());
    }

    @Test
    void title_isShow_returnsTrue() {
        Title title = new Title(1L, "show", "Test", null, 2020, 5.0);
        assertTrue(title.isShow());
        assertFalse(title.isMovie());
    }

    @Test
    void title_isMovie_returnsTrue() {
        Title title = new Title(1L, "movie", "Test", null, 2020, 5.0);
        assertTrue(title.isMovie());
        assertFalse(title.isShow());
    }

    @Test
    void category_createsCategory() {
        Category category = new Category(1L, "Drama");
        assertEquals("Drama", category.getName());
    }

    @Test
    void artwork_createsArtwork() {
        Artwork a = new Artwork(1L, 1L, "url", 500, 750, "poster");
        assertEquals("poster", a.getType());
    }
}