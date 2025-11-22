package com.himanshu.EnterpriseOperationsManager.error.customException;

public class InvalidRequestException extends RuntimeException {
    public InvalidRequestException(String message) {
        super(message);
    }
}
