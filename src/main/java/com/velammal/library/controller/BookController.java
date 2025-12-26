package com.velammal.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velammal.library.dto.BookDTO;
import com.velammal.library.model.Book;
import com.velammal.library.service.BookService;

@RestController // @Controller + @ResponseBody // RESTful web service
@RequestMapping("/api/book")
public class BookController {

	@Autowired
	BookService bookService;

	// Book msg
	@GetMapping("/message")
	public String bookMessage() {

		String msg = bookService.bookMsg();

		return msg;
	}

	@PostMapping("/add")
	public ResponseEntity<Book> addBookDetails(@RequestBody BookDTO bookDto) {
		Book saved = bookService.insertBookDetails(bookDto);
		return new ResponseEntity<>(saved, HttpStatus.CREATED);
	}

	@PutMapping("/update")
	public ResponseEntity<String> updateDetails(@RequestBody BookDTO bookDto) {
		boolean updated = bookService.updateBookDetails(bookDto);
		if (updated) {
			return ResponseEntity.ok("true");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book not found or update failed");
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookDetailsById(@PathVariable Long id) {
		Book details = bookService.getBookDetailsById(id);
		if (details != null) {
			return ResponseEntity.ok(details);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<Book>> getAllBookDetails() {
		List<Book> list = bookService.getAllBookDetails();
		return ResponseEntity.ok(list); // 200 OK
	}

}
