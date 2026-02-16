package com.issuemanagement.user.repository;

import com.issuemanagement.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository interface for User entity.
 * Provides database operations for user management.
 */
public interface UserRepository extends JpaRepository<User, Integer> {
    /**
     * Find a user by their email address.
     *
     * @param email the email to search for
     * @return Optional containing the user if found, empty otherwise
     */
    Optional<User> findByEmail(String email);

    /**
     * Find a user by their name.
     *
     * @param name the name to search for
     * @return Optional containing the user if found, empty otherwise
     */
    Optional<User> findByName(String name);

    /**
     * Count users with a specific email address.
     * Useful for checking email uniqueness.
     *
     * @param email the email to count
     * @return the number of users with this email
     */
    Integer countByEmail(String email);
}
