package com.velammal.library.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.velammal.library.dto.BookDTO;
import com.velammal.library.model.Book;
import com.velammal.library.repository.BookRepository;
import com.velammal.library.service.BookService;

@Service
public class BookServiceImpl implements BookService {

	private static final Logger logger = LoggerFactory.getLogger(BookServiceImpl.class);

	@Autowired
	BookRepository bookRepository;

	@Override
	public String bookMsg() {

		return "Ikigai-About japanese life";
	}

	@Override
	public Book insertBookDetails(BookDTO bookDto) {

		logger.info("Request for book: {}", bookDto.toString());

		Book book = new Book();

		BeanUtils.copyProperties(bookDto, book);

		return bookRepository.save(book);
	}

	@Override
	public boolean updateBookDetails(BookDTO bookDto) {

		logger.info("Request for book: {}", bookDto.toString());

		try {
			// Avoids NullPointerException
			Optional<Book> optionalDetails = bookRepository.findById(bookDto.getId());

			if (optionalDetails.isPresent()) {

				Book book = optionalDetails.get();

				book.setCategory(bookDto.getCategory());
				book.setAvailable(bookDto.isAvailable());

				bookRepository.save(book);

				return true;
			} else {
				logger.warn("Book with ID {} not found", bookDto.getId());
				return false;
			}

		} catch (Exception e) {
			logger.error("Error while updating Book with ID {}: {}", bookDto.getId(), e.getMessage(), e);
			return false;
		}

	}

	@Override
	public Book getBookDetailsById(Long id) {

		logger.info("book id: {}", id);

		Optional<Book> optionalDetails = bookRepository.findById(id);
		return optionalDetails.get();
	}

	@Override
	public List<Book> getAllBookDetails() {
		
		List<Book>  books =	bookRepository.findAll();
		
		 logger.info("books details: {}",books);
		
		return books;
	}

}
