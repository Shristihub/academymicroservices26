package com.bookapp.service;

import java.util.List;

import com.bookapp.model.Book;

public interface IBookService {

	List<Book> getAllBooks();
	Book getById(int bookId);
	List<Book> getByAuthor(String author);
}
