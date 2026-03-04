package io.fablabs.helloboot.bookmarks.rest.dtos;

import java.time.LocalDateTime;

public record BookmarkResponse(
        Long id,
        String title,
        String description,
        LocalDateTime createDate) {
}
