package com.project.reactive_bookstore.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.project.reactive_bookstore.entity.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface BookRepository extends ReactiveCrudRepository<Book, Integer>
{

	Mono<Book> findByName(String name) ;
	
	Flux<Book> findByAuthor(String author) ;
	
	Flux<Book> findByPublisher(String publisher) ;
	
	Mono<Book> findByNameAndAuthor(String name, String author) ;
	
	@Query("select * from book where book_name like :bookName")
	Flux<Book> searchWithTitle(String bookName) ; 
	
	
}
