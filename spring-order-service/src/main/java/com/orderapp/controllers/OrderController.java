package com.orderapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.orderapp.model.Book;
import com.orderapp.service.IOrderService;

@RestController
@RequestMapping("/order-service/v1")
public class OrderController {
	
	@Autowired
	private IOrderService orderService;

//	http://localhost:8082/order-service/v1/orders/place-order/1
	@GetMapping("/orders/place-order/{bookId}")
	String placeOrder(@PathVariable int bookId){
		return orderService.placeOrder(bookId);
	}
	
//	http://localhost:8082/order-service/v1/orders/view-books
	@GetMapping("/orders/view-books")
	List<Book> viewAllBooks(){
		return orderService.getAllBooks();
	}
	
//	http://localhost:8082/order-service/v1/orders/view-books/author/Robin
	@GetMapping("/orders/view-books/author/{author}")
	List<Book> viewBooksByAuthor(@PathVariable String author){
		return orderService.getByAuthor(author);
	}
	
}








