package com.project.reactive_bookstore.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.project.reactive_bookstore.handler.CustomerHandler;

@Configuration
public class RouterConfiguration 
{
	
	
	@Bean
	public RouterFunction<ServerResponse> routerFunction(CustomerHandler handler)
	{
		return RouterFunctions.route()
				.GET("/router/customers", handler::getCustomers)
				.GET("/router/customers/{id}", handler:: getById)
				.build() ;		
	}
	
//	@Bean
//	public RouterFunction<ServerResponse> routerException(CustomerHandler handler)
//	{
//		return RouterFunctions.route(RequestPredicates.GET("/router/error"), handler::getException) ;
//	}
//	

}
