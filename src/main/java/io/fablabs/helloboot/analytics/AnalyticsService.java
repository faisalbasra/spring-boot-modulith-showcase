package io.fablabs.helloboot.analytics;

import io.fablabs.helloboot.bookmarks.BookmarksAPI;
import io.fablabs.helloboot.bookmarks.domain.models.BookmarkEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    private final BookmarksAPI bookmarksAPI;

    public AnalyticsService(BookmarksAPI bookmarksAPI) {
        this.bookmarksAPI = bookmarksAPI;
    }

    @ApplicationModuleListener
    public void onBookmarkEvent(BookmarkEvent event) {
        System.out.println("Received event: " + event.action() + " for bookmark: " + event.bookmarkId());
        System.out.println("Current total bookmarks: " + bookmarksAPI.findAll().size());
    }
}