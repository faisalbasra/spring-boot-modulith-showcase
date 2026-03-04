package io.fablabs.helloboot.bookmarks.rest.controllers;

import static org.assertj.core.api.Assertions.assertThat;

import io.fablabs.helloboot.BaseIT;
import io.fablabs.helloboot.bookmarks.rest.dtos.BookmarkResponse;
import io.fablabs.helloboot.bookmarks.rest.dtos.CreateBookmarkRequest;
import io.fablabs.helloboot.bookmarks.rest.dtos.UpdateBookmarkRequest;
import org.junit.jupiter.api.Test;
import io.fablabs.helloboot.bookmarks.domain.BookmarkService;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import java.util.List;

class BookmarkControllerTests extends BaseIT {

    @Autowired
    private BookmarkService bookmarkService;

    @BeforeEach
    void setUp() {
        bookmarkService.findAll().forEach(b -> bookmarkService.delete(b.id()));
    }

    @Test    void shouldFindAllBookmarks() {
        createBookmark("Title 1", "Desc 1");
        createBookmark("Title 2", "Desc 2");

        webTestClient.get()
                .uri("/api/bookmarks")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BookmarkResponse.class)
                .value(bookmarks -> {
                    assertThat(bookmarks).hasSize(2);
                });
    }

    @Test
    void shouldFindBookmarkById() {
        BookmarkResponse saved = createBookmark("Title 1", "Desc 1");

        webTestClient.get()
                .uri("/api/bookmarks/{id}", saved.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(BookmarkResponse.class)
                .value(bookmark -> {
                    assertThat(bookmark.id()).isEqualTo(saved.id());
                    assertThat(bookmark.title()).isEqualTo("Title 1");
                });
    }

    @Test
    void shouldCreateBookmark() {
        CreateBookmarkRequest request = new CreateBookmarkRequest("New Title", "New Desc");

        webTestClient.post()
                .uri("/api/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(BookmarkResponse.class)
                .value(bookmark -> {
                    assertThat(bookmark.id()).isNotNull();
                    assertThat(bookmark.title()).isEqualTo("New Title");
                });
    }

    @Test
    void shouldUpdateBookmark() {
        BookmarkResponse saved = createBookmark("Old Title", "Old Desc");
        UpdateBookmarkRequest request = new UpdateBookmarkRequest("Updated Title", "Updated Desc");

        webTestClient.put()
                .uri("/api/bookmarks/{id}", saved.id())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody(BookmarkResponse.class)
                .value(bookmark -> {
                    assertThat(bookmark.title()).isEqualTo("Updated Title");
                });
    }

    @Test
    void shouldDeleteBookmark() {
        BookmarkResponse saved = createBookmark("Title to delete", "Desc");

        webTestClient.delete()
                .uri("/api/bookmarks/{id}", saved.id())
                .exchange()
                .expectStatus().isNoContent();

        webTestClient.get()
                .uri("/api/bookmarks/{id}", saved.id())
                .exchange()
                .expectStatus().isNotFound();
    }

    private BookmarkResponse createBookmark(String title, String description) {
        CreateBookmarkRequest request = new CreateBookmarkRequest(title, description);
        return webTestClient.post()
                .uri("/api/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(BookmarkResponse.class)
                .returnResult()
                .getResponseBody();
    }
}
