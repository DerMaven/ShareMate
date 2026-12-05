package org.example.sharemate.user.exception;

public class UserWithRequestedNameExists extends RuntimeException {
    public UserWithRequestedNameExists(String message) {
        super(message);
    }
}
