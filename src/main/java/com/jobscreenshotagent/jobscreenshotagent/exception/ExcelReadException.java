package com.jobscreenshotagent.jobscreenshotagent.exception;


public class ExcelReadException extends RuntimeException {

    public ExcelReadException(String message) {
        super(message);
    }

    public ExcelReadException(String message, Throwable cause) {
        super(message, cause);
    }
}