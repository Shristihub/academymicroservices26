package com.orderapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.orderapp.model.Book;

@Service
public class OrderServiceImpl implements IOrderService {
	
	@Autowired
	private RestClient restClient;
	
	private String BASEURL = "http://BOOK-SERVICE/book-service/v1/books";

	@Override
	public String placeOrder(int bookId) {
//		http://localhost:8081/book-service/v1/books/bookId/1
		Book book = restClient.get()
				 .uri(BASEURL.concat("/bookId/{bookId}"), bookId)
				 .retrieve()
				 .body(Book.class);
		String status = book!=null?"order placed":"order not placed";
		return status;
	}

	@Override
	public List<Book> getAllBooks() {
//		http://localhost:8081/book-service/v1/books
		return restClient.get()
		  .uri(BASEURL)
		  .retrieve()
		  .body(new ParameterizedTypeReference<>() {});
	
	}

	@Override
	public List<Book> getByAuthor(String author) {
//		http://localhost:8081/book-service/v1/books/author?author=Robin
		return restClient.get()
				  .uri(BASEURL.concat("/author?author={author}"), author)
				  .retrieve()
				  .body(new ParameterizedTypeReference<>() {});
		
	}

}


