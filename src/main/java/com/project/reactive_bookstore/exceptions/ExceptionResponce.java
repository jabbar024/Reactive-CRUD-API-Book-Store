package com.project.reactive_bookstore.exceptions;

import java.time.LocalDateTime;

public class ExceptionResponce 
{
	private int statusCode ;
	private String message ;
	private LocalDateTime time;
	
	public ExceptionResponce() 
	{
		
	}

	public ExceptionResponce(int statusCode, String message, LocalDateTime time) {
		super();
		this.statusCode = statusCode;
		this.message = message;
		this.time = time;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public String getMsg() {
		return message;
	}

	public void setMsg(String message) {
		this.message = message;
	}

	public LocalDateTime getTime() {
		return time;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}
	
	
	
	

}
