package com.bookapp.util;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bookapp.model.Book;

@Component
public class BookDetails {

	public List<Book> showBooks(){
		return Arrays.asList(
				new Book("Java",1,900,"Kathy"),
				new Book("Leadership",2,340,"Robin"),
				new Book("The Monk",3,870,"Robin"),
				new Book("Seven Habits",4,980,"Steve"),
				new Book("The 5am club",5,980,"Robin")
				);
	}
}
