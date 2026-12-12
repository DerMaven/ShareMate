package org.example.sharemate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUserWithRequestedNameExistsException(UserWithRequestedNameExists e) {
        return new ErrorResponse("Возникла ошибка в имени пользователя (такой логин уже существует)", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUserWithRequestedEmailExistsException(UserWithRequestedEmailExists e) {
        return new ErrorResponse("Возникла ошибка в почте пользователя (такая почта уже существует)", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleUserNoEmailException(UserNoEmailException e) {
        return new ErrorResponse("Возникла ошибка в почте пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleUserNoNameException(UserNoNameException e) {
        return new ErrorResponse("Возникла ошибка в имени пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUserNotFoundException(UserNotFoundException e) {
        return new ErrorResponse("Возникла ошибка несуществующего пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleUserIsNullException(UserIsNullException e) {
        return new ErrorResponse("Возникла ошибка несуществующего (null) пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUserExistsException(UserExistsException e) {
        return new ErrorResponse("Возникла ошибка существующего пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUserDuplicateNameException(UserDuplicateNameException e) {
        return new ErrorResponse("Возникла ошибка дубликата имени пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUserDuplicateEmailException(UserDuplicateEmailException e) {
        return new ErrorResponse("Возникла ошибка дубликата почты пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidUserIdException(InvalidUserIdException e) {
        return new ErrorResponse("Возникла ошибка неверного ID пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidUserEmailException(InvalidUserEmailException e) {
        return new ErrorResponse("Возникла ошибка неверной почты пользователя", e.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleException(Throwable t) {
        return new ErrorResponse("Возникла внезапная ошибка", t.getMessage());
    }

    @Getter
    @RequiredArgsConstructor
    public static class ErrorResponse {
        private final String error;
        private final String description;
    }
}
