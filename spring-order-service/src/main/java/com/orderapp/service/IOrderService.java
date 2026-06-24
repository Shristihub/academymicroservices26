package com.orderapp.service;

import java.util.List;

import com.orderapp.model.Book;

public interface IOrderService {

	String placeOrder( int bookId);
	List<Book> getAllBooks();
	List<Book> getByAuthor(String author);
}
