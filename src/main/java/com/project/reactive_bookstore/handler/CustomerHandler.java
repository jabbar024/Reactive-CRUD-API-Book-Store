package com.project.reactive_bookstore.handler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.project.reactive_bookstore.entity.Customer;
import com.project.reactive_bookstore.exceptions.ExceptionResponce;
import com.project.reactive_bookstore.exceptions.ResourceNotFound;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class CustomerHandler 
{
	Flux<Customer> customerList = Flux.just(
			new Customer(1, "Jabbar"),
			new Customer(2, "Rishab"),
			new Customer(3, "Ketan"),
			new Customer(4, "Bhausaheb"),
			new Customer(5, "Umesh"),
			new Customer(6, "Wasim")
			) ;
	
	public Mono<ServerResponse> getCustomers(ServerRequest request)
	{	
		return ServerResponse.ok().body(customerList, Customer.class) ;
	}
	
	
	public Mono<ServerResponse> getById(ServerRequest request)
	{ 
		int id = Integer.parseInt(request.pathVariable("id")) ;
		
		return customerList.filter(c->c.getId()==id)
				.singleOrEmpty()
				.switchIfEmpty(Mono.error(new ResourceNotFound("Customer Not Found With Id : "+id)))
				.flatMap(c->ServerResponse.ok().bodyValue(c))
				.onErrorResume(ResourceNotFound.class, (ex)->{ 
					return ServerResponse.status(HttpStatus.NOT_FOUND)
					.bodyValue(new ExceptionResponce(HttpStatus.NOT_FOUND.value(), ex.getMessage(), LocalDateTime.now())) ;
				}) ;
		
	} 
	
//	public Mono<ServerResponse> getException(ServerRequest request)
//	{
//		throw new RuntimeException("Eception Occured") ;
//	}

}
