package ru.ulstu.backend.api.exception;

public class NotFoundException extends RuntimeException {
    public <T> NotFoundException(Class<T> myClass, int id) {
        super(String.format("%s with id %s is not found", myClass.getSimpleName(), id));
    }
}
