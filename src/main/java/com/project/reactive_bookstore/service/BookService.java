package com.project.reactive_bookstore.service;

import com.project.reactive_bookstore.entity.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BookService 
{
	public Mono<Book> create(Book book) ;
	
	public Flux<Book> getAll() ;
	
	public Mono<Book> getById(int BookId) ;
	
	public Mono<Book> update(Book book, int bookId) ;
	
	public Mono<Void> deleteById(int BookId) ;
	
	public Flux<Book> search(String query) ;
	
	
}
