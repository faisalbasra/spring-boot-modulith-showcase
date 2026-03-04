package io.fablabs.helloboot.bookmarks.domain.models;

import java.time.LocalDateTime;

public record Bookmark(Long id, String title, String description, LocalDateTime createdAt) {
}
