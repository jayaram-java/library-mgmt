package com.velammal.library.service;

import java.util.List;

import com.velammal.library.dto.BookDTO;
import com.velammal.library.model.Book;

public interface BookService {
	
	String bookMsg();
	
	Book insertBookDetails(BookDTO bookDto);
	
	boolean updateBookDetails(BookDTO bookDto);
	
	Book getBookDetailsById(Long id);
	
	List<Book> getAllBookDetails();

}
