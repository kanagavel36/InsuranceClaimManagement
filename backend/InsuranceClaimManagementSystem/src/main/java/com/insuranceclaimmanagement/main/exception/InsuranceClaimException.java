package com.insuranceclaimmanagement.main.exception;

public class InsuranceClaimException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    public InsuranceClaimException() {
        super();
    }
    
    public InsuranceClaimException(String message) {
        super(message);
    }
    
    public InsuranceClaimException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public InsuranceClaimException(Throwable cause) {
        super(cause);
    }
}