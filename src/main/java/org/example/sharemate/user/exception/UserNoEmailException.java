package org.example.sharemate.user.exception;

public class UserNoEmailException extends RuntimeException {
    public UserNoEmailException(String message) {
        super(message);
    }
}
