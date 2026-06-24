package com.bookapp.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bookapp.model.Book;
import com.bookapp.util.BookDetails;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService{
	
	
	private final BookDetails bookDetails;
		
	@Override
	public List<Book> getAllBooks() {
		return bookDetails.showBooks();
	}

	@Override
	public Book getById(int bookId) {
		Optional<Book> optBook =  bookDetails.showBooks()
				.stream()
				.filter(book->book.getBookId()==bookId)
				.findFirst();
		if(optBook.isPresent())
			return optBook.get();
		return null;
	}

	@Override
	public List<Book> getByAuthor(String author) {
		return bookDetails.showBooks()
					.stream()
					.filter(book->book.getAuthor().equals(author))
					.collect(Collectors.toList());
	}

}




