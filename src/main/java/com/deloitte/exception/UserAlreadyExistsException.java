package com.deloitte.exception;

/**
 * Thrown during registration when a user attempts to sign up
 * with an email address that is already registered in the system.
 */
public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String email) {
        super("A user with email '" + email + "' already exists");
    }
}
