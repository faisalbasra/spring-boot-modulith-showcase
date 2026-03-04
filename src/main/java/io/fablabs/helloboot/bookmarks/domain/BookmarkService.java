package io.fablabs.helloboot.bookmarks.domain;

import io.fablabs.helloboot.bookmarks.domain.models.Bookmark;
import io.fablabs.helloboot.bookmarks.domain.models.BookmarkEvent;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BookmarkService(BookmarkRepository bookmarkRepository, ApplicationEventPublisher eventPublisher) {
        this.bookmarkRepository = bookmarkRepository;
        this.eventPublisher = eventPublisher;
    }

    public List<Bookmark> findAll() {
        eventPublisher.publishEvent(new BookmarkEvent("LIST_ALL", null));
        return bookmarkRepository.findAll().stream()
                .map(this::mapToBookmark)
                .collect(Collectors.toList());
    }

    public Optional<Bookmark> findById(Long id) {
        return bookmarkRepository.findById(id).map(this::mapToBookmark);
    }

    public Bookmark create(String title, String description) {
        BookmarkEntity bookmark = new BookmarkEntity(title, description);
        return mapToBookmark(bookmarkRepository.save(bookmark));
    }

    public Optional<Bookmark> update(Long id, String title, String description) {
        return bookmarkRepository.findById(id).map(bookmark -> {
            bookmark.setTitle(title);
            bookmark.setDescription(description);
            return mapToBookmark(bookmarkRepository.save(bookmark));
        });
    }

    public void delete(Long id) {
        bookmarkRepository.deleteById(id);
    }

    private Bookmark mapToBookmark(BookmarkEntity entity) {
        return new Bookmark(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }
}
