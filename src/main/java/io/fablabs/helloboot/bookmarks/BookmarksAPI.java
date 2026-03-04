package io.fablabs.helloboot.bookmarks;

import io.fablabs.helloboot.bookmarks.domain.BookmarkService;
import io.fablabs.helloboot.bookmarks.domain.models.Bookmark;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class BookmarksAPI {

    private final BookmarkService bookmarkService;

    public BookmarksAPI(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    public List<Bookmark> findAll() {
        return bookmarkService.findAll();
    }

    public Optional<Bookmark> findById(Long id) {
        return bookmarkService.findById(id);
    }

    public Bookmark create(String title, String description) {
        return bookmarkService.create(title, description);
    }

    public Optional<Bookmark> update(Long id, String title, String description) {
        return bookmarkService.update(id, title, description);
    }

    public void delete(Long id) {
        bookmarkService.delete(id);
    }
}
