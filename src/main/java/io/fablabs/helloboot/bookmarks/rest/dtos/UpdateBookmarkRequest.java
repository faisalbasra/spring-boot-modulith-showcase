package io.fablabs.helloboot.bookmarks.rest.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateBookmarkRequest(
        @NotBlank(message = "Title is required") String title,
        String description) {
}
