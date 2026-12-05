package org.example.sharemate.user.exception;

public class UserWithRequestedEmailExists extends RuntimeException {
    public UserWithRequestedEmailExists(String message) {
        super(message);
    }
}
