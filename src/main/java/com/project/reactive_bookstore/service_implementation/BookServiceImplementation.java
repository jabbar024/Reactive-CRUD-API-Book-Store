package com.project.reactive_bookstore.service_implementation;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.reactive_bookstore.entity.Book;
import com.project.reactive_bookstore.exceptions.ResourceNotFound;
import com.project.reactive_bookstore.repository.BookRepository;
import com.project.reactive_bookstore.service.BookService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookServiceImplementation implements BookService
{
	@Autowired
	private BookRepository bookRepository ;
	
	@Override
	public Mono<Book> create(Book book) 
	{
		Mono<Book> storedBook =  bookRepository.save(book) ;
		return storedBook ;

	}

	@Override
	public Flux<Book> getAll() 
	{
		Flux<Book> responce = bookRepository.findAll() ;
		return responce ;
	}

	@Override
	public Mono<Book> getById(int bookId) 
	{
		Mono<Book> responce =  bookRepository.findById(bookId).switchIfEmpty(Mono.error(new ResourceNotFound("Book Not found With ID : "+bookId))) ;	
		return responce ; 
	}

	@Override
	public Mono<Book> update(Book book, int bookId) 
	{
		Mono<Book> oldBook = getById(bookId) ;
		
		 return oldBook.flatMap(newBook->{
			newBook.setName(book.getName()) ;
			newBook.setAuthor(book.getAuthor()) ;
			newBook.setBookDiscrioption(book.getBookDiscrioption()) ;
			newBook.setPublisher(book.getPublisher()) ;
			
			return bookRepository.save(newBook) ;
		});
		
	}

	@Override
	public Mono<Void> deleteById(int BookId) {
		return getById(BookId).flatMap(book->bookRepository.delete(book)) ;
	}

	@Override
	public Flux<Book> search(String query) {
		return bookRepository.searchWithTitle("%"+query+"%") ;
	}
	

}
