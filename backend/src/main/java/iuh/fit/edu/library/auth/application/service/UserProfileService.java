package iuh.fit.edu.library.auth.application.service;

import iuh.fit.edu.library.auth.domain.model.User;

/**
 * Application service for reading and updating the profile of the currently
 * authenticated user. Resolves the user by the username carried in the JWT.
 */
public interface UserProfileService {

    /**
     * Loads the user owning the given username.
     *
     * @param username the authenticated principal's username
     * @return the matching user
     */
    User getByUsername(String username);

    /**
     * Updates the editable profile fields of the user owning the username.
     *
     * @param username the authenticated principal's username
     * @param fullName the new full name
     * @return the updated user
     */
    User updateProfile(String username, String fullName);
}
