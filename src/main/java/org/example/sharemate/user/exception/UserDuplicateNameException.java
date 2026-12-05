package org.example.sharemate.user.exception;

public class UserDuplicateNameException extends RuntimeException {
    public UserDuplicateNameException(String message) {
        super(message);
    }
}
