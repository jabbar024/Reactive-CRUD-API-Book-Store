package com.project.reactive_bookstore.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("book")
public class Book 
{
	@Id
	@Column("book_id")
	private int id ;
	
	@Column("book_name")
	private String name ;
	
	@Column("book_desc")
	private String bookDiscrioption ;
	
	private String publisher ;
	
	private String author ;
	
	
	public Book() {

	}

	public Book(int id, String name, String bookDiscrioption, String publisher, String author) {
		super();
		this.id = id;
		this.name = name;
		this.bookDiscrioption = bookDiscrioption;
		this.publisher = publisher;
		this.author = author;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBookDiscrioption() {
		return bookDiscrioption;
	}

	public void setBookDiscrioption(String bookDiscrioption) {
		this.bookDiscrioption = bookDiscrioption;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}
	
}
