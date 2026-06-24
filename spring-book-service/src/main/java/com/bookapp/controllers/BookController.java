package com.bookapp.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookapp.model.Book;
import com.bookapp.service.IBookService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/book-service/v1")
@RequiredArgsConstructor
public class BookController {
	
	private final IBookService bookService;
	
//	http://localhost:8081/book-service/v1/books
	@GetMapping("/books")
	List<Book> viewAllBooks(){
		return bookService.getAllBooks();
	}
//	http://localhost:8081/book-service/v1/books/bookId/1
	@GetMapping("/books/bookId/{bookId}")
	Book getBookById(@PathVariable int bookId) {
		return bookService.getById(bookId);
	}
	
//	http://localhost:8081/book-service/v1/books/author?author=Robin
	@GetMapping("/books/author")
	List<Book> viewBooksByAuthor(@RequestParam String author){
		return bookService.getByAuthor(author);
	}
	
	
	
	

}
