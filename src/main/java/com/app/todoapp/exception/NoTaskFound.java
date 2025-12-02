package com.app.todoapp.exception;

public class NoTaskFound extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NoTaskFound(String message) {

		super(message);

	}

}
