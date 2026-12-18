package com.exception;

public class InvalidLearnerIdException extends RuntimeException {
    public InvalidLearnerIdException(String message) {
        super(message);
    }
}
