package com.velammal.library.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.velammal.library.dto.BookDTO;
import com.velammal.library.model.Book;
import com.velammal.library.service.BookService;

public class BookControllerTest {

	@Mock
	private BookService bookService;

	@InjectMocks
	private BookController bookController;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
    void bookMessage_shouldReturnMessageFromService() {
        when(bookService.bookMsg()).thenReturn("Hello Book");

        String result = bookController.bookMessage();

        assertEquals("Hello Book", result);
        verify(bookService, times(1)).bookMsg();
    }

	@Test
	void addBookDetails_shouldReturnCreatedBook() {
		BookDTO dto = new BookDTO();
		dto.setTitle("New Book");

		Book saved = new Book();
		saved.setId(1L);
		saved.setTitle("New Book");

		when(bookService.insertBookDetails(dto)).thenReturn(saved);

		ResponseEntity<?> response = bookController.addBookDetails(dto);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals(saved, response.getBody());
		verify(bookService, times(1)).insertBookDetails(dto);
	}

	@Test
	void updateDetails_whenUpdateSuccessful_shouldReturnOk() {
		BookDTO dto = new BookDTO();
		dto.setId(1L);

		when(bookService.updateBookDetails(dto)).thenReturn(true);

		ResponseEntity<?> response = bookController.updateDetails(dto);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals("Update successful", response.getBody());
		verify(bookService, times(1)).updateBookDetails(dto);
	}

	@Test
	void updateDetails_whenUpdateFails_shouldReturnNotFound() {
		BookDTO dto = new BookDTO();
		dto.setId(1L);

		when(bookService.updateBookDetails(dto)).thenReturn(false);

		ResponseEntity<?> response = bookController.updateDetails(dto);

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
		assertEquals("Book not found or update failed", response.getBody());
		verify(bookService, times(1)).updateBookDetails(dto);
	}

	@Test
	void getBookDetailsById_whenFound_shouldReturnBook() {
		Book book = new Book();
		book.setId(1L);

		when(bookService.getBookDetailsById(1L)).thenReturn(book);

		ResponseEntity<?> response = bookController.getBookDetailsById(1L);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(book, response.getBody());
		verify(bookService, times(1)).getBookDetailsById(1L);
	}

	@Test
    void getBookDetailsById_whenNotFound_shouldReturnNotFound() {
        when(bookService.getBookDetailsById(1L)).thenReturn(null);

        ResponseEntity<?> response = bookController.getBookDetailsById(1L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(bookService, times(1)).getBookDetailsById(1L);
    }

	@Test
	void getAllBookDetails_shouldReturnList() {
		Book b1 = new Book();
		b1.setId(1L);
		Book b2 = new Book();
		b2.setId(2L);
		List<Book> list = Arrays.asList(b1, b2);

		when(bookService.getAllBookDetails()).thenReturn(list);

		ResponseEntity<?> response = bookController.getAllBookDetails();

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(list, response.getBody());
		verify(bookService, times(1)).getAllBookDetails();
	}
}
