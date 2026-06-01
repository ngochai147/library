package iuh.fit.edu.library.book.application.event;

import iuh.fit.edu.library.shared.realtime.RealtimeAction;

/**
 * Internal Spring application event published by {@code BookServiceImpl}
 * whenever a book is created, updated or deleted. Carries only the affected
 * book id and the {@link RealtimeAction} so a listener can fan it out over
 * realtime channels without coupling the service to the realtime module.
 *
 * @param bookId the affected book id
 * @param action what happened to the book
 */
public record BookChangedEvent(Long bookId, RealtimeAction action) {
}
