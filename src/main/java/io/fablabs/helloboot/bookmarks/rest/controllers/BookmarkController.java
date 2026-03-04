package io.fablabs.helloboot.bookmarks.rest.controllers;

import io.fablabs.helloboot.bookmarks.domain.BookmarkService;
import io.fablabs.helloboot.bookmarks.domain.models.Bookmark;
import io.fablabs.helloboot.bookmarks.rest.dtos.BookmarkResponse;
import io.fablabs.helloboot.bookmarks.rest.dtos.CreateBookmarkRequest;
import io.fablabs.helloboot.bookmarks.rest.dtos.UpdateBookmarkRequest;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookmarks")
class BookmarkController {

    private final BookmarkService bookmarkService;

    BookmarkController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    @GetMapping
    public List<BookmarkResponse> findAll() {
        return bookmarkService.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookmarkResponse> findById(@PathVariable Long id) {
        return bookmarkService.findById(id)
                .map(this::mapToResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BookmarkResponse> create(@RequestBody @Valid CreateBookmarkRequest request) {
        Bookmark bookmark = bookmarkService.create(request.title(), request.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponse(bookmark));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookmarkResponse> update(@PathVariable Long id, @RequestBody @Valid UpdateBookmarkRequest request) {
        return bookmarkService.update(id, request.title(), request.description())
                .map(this::mapToResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookmarkService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private BookmarkResponse mapToResponse(Bookmark bookmark) {
        return new BookmarkResponse(
                bookmark.id(),
                bookmark.title(),
                bookmark.description(),
                bookmark.createdAt()
        );
    }
}
