package com.project.reactive_bookstore.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.reactive_bookstore.entity.Book;
import com.project.reactive_bookstore.service.BookService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("books")
public class BookController 
{
	@Autowired
	private BookService bookService ;
	
	@PostMapping
	public Mono<Book> create(@RequestBody Book book)
	{
		return bookService.create(book) ;
	}

	@GetMapping
	public Flux<Book> getAll()
	{
		return bookService.getAll() ;
	}
	
	@GetMapping("/{bookId}")
	public Mono<Book> getById(@PathVariable int bookId)
	{
		return bookService.getById(bookId) ;
	}
	
	@PutMapping("/{bookId}")
	public Mono<Book> update(@RequestBody Book book, @PathVariable int bookId)
	{
		return bookService.update(book, bookId) ;
	}
	
	
	@DeleteMapping("/{bookId}")
	public Mono<Void> deleteById(@PathVariable int bookId)
	{
		return bookService.deleteById(bookId) ;
	}
	
	@GetMapping("/search")
	public Flux<Book> search(@RequestParam String query) 
	{
		return bookService.search(query) ;
	}
}
