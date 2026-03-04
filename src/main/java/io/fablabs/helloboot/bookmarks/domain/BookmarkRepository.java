package io.fablabs.helloboot.bookmarks.domain;

import org.springframework.data.jpa.repository.JpaRepository;

interface BookmarkRepository extends JpaRepository<BookmarkEntity, Long> {
}
