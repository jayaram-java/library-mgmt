package com.velammal.library.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.velammal.library.dto.BookDTO;
import com.velammal.library.model.Book;
import com.velammal.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class BookServiceImplTest {

	@Mock
	private BookRepository bookRepository;

	@InjectMocks
	private BookServiceImpl bookService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void bookMsg_shouldReturnStaticMessage() {
		String msg = bookService.bookMsg();

		assertEquals("Ikigai-About japanese life", msg);
	}

	@Test
	void insertBookDetails_shouldSaveAndReturnBook() {
		BookDTO dto = new BookDTO();
		dto.setId(1L);
		dto.setTitle("Test");
		dto.setCategory("Fiction");
		dto.setAvailable(true);

		Book savedBook = new Book();
		savedBook.setId(1L);
		savedBook.setTitle("Test");
		savedBook.setCategory("Fiction");
		savedBook.setAvailable(true);

		when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

		Book result = bookService.insertBookDetails(dto);

		assertNotNull(result);
		assertEquals(1L, result.getId());
		assertEquals("Test", result.getTitle());
		verify(bookRepository, times(1)).save(any(Book.class));
	}

	@Test
	void updateBookDetails_whenBookExists_shouldUpdateAndReturnTrue() {
		BookDTO dto = new BookDTO();
		dto.setId(1L);
		dto.setCategory("Updated");
		dto.setAvailable(false);

		Book existing = new Book();
		existing.setId(1L);
		existing.setCategory("Old");
		existing.setAvailable(true);

		when(bookRepository.findById(1L)).thenReturn(Optional.of(existing));
		when(bookRepository.save(existing)).thenReturn(existing);

		boolean result = bookService.updateBookDetails(dto);

		assertTrue(result);
		assertEquals("Updated", existing.getCategory());
		assertFalse(existing.isAvailable());
		verify(bookRepository, times(1)).findById(1L);
		verify(bookRepository, times(1)).save(existing);
	}

	@Test
	void updateBookDetails_whenBookNotFound_shouldReturnFalse() {
		BookDTO dto = new BookDTO();
		dto.setId(1L);

		when(bookRepository.findById(1L)).thenReturn(Optional.empty());

		boolean result = bookService.updateBookDetails(dto);

		assertFalse(result);
		verify(bookRepository, times(1)).findById(1L);
		verify(bookRepository, never()).save(any(Book.class));
	}

	@Test
	void updateBookDetails_whenException_shouldReturnFalse() {
		BookDTO dto = new BookDTO();
		dto.setId(1L);

		when(bookRepository.findById(1L)).thenThrow(new RuntimeException("DB error"));

		boolean result = bookService.updateBookDetails(dto);

		assertFalse(result);
	}

	@Test
	void getBookDetailsById_shouldReturnBookFromRepository() {
		Book book = new Book();
		book.setId(1L);

		when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

		Book result = bookService.getBookDetailsById(1L);

		assertNotNull(result);
		assertEquals(1L, result.getId());
		verify(bookRepository, times(1)).findById(1L);
	}

	@Test
	void getAllBookDetails_shouldReturnListOfBooks() {
		Book b1 = new Book();
		b1.setId(1L);
		Book b2 = new Book();
		b2.setId(2L);

		when(bookRepository.findAll()).thenReturn(Arrays.asList(b1, b2));

		List<Book> result = bookService.getAllBookDetails();

		assertEquals(2, result.size());
		verify(bookRepository, times(1)).findAll();
	}

}
