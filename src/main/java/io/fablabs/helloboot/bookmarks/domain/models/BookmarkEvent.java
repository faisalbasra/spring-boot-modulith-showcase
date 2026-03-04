package io.fablabs.helloboot.bookmarks.domain.models;

public record BookmarkEvent(String action, Long bookmarkId) {
}
