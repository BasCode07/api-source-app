package com.bascode.exception;

public class DuplicateClientException extends RuntimeException {
   
	private static final long serialVersionUID = 1L;

	public DuplicateClientException(String message) {
        super(message);
    }
}
