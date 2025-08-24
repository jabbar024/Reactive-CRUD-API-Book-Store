package com.project.reactive_bookstore;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.project.reactive_bookstore.repository.BookRepository;

import reactor.test.StepVerifier;

@SpringBootTest
public class BookRepositoryTesting 
{
	@Autowired
	private BookRepository bookRepository ;
	@Test
	public void findMethodTesting()
	{
		
//		StepVerifier.create(bookRepository.findByName("The Power of Now"))
//			.expectNextCount(1)
//			.verifyComplete() ;
		
//		bookRepository.findByAuthor("Ankur warikoo")
//		.as(StepVerifier::create)
//		.expectNextCount(2)
//		.verifyComplete() ;
		
//		bookRepository.findByPublisher("Westland Publications")
//		.as(StepVerifier::create)
//		.expectNextCount(2)
//		.verifyComplete() ;
		
//		bookRepository.findByNameAndAuthor("Think Like a Monk", "Jay Shetty")
//		.as(StepVerifier::create) 
//		.expectNextCount(1)
//		.verifyComplete() ;
	}
	
	@Test
	public void queryMethodTesting()
	{
		
		bookRepository.searchWithTitle("A%")
		.as(StepVerifier::create)
		.expectNextCount(7)
		.verifyComplete() ;
		
	}

	
	

}
