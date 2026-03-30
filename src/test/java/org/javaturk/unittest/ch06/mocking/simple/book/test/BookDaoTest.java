package org.javaturk.unittest.ch06.mocking.simple.book.test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Arrays;
import java.util.List;

import org.javaturk.unittest.ch06.mocking.simple.book.Book;
import org.javaturk.unittest.ch06.mocking.simple.book.BookDao;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class BookDaoTest {
	
	private static BookDao bookDao;
	private static Book book1;
	private static Book book2;
	private static Book book3;

	@BeforeAll
	public static void setUp() {
		bookDao = new BookDao();
		book1 = new Book("8131721019", "Compilers Principles", Arrays.asList("D. Jeffrey Ulman", "Ravi Sethi", "Alfred V. Aho", "Monica S. Lam"),
				"Pearson Education Singapore Pte Ltd", 2008, 1009, "BOOK_IMAGE");
		bookDao.addBook(book1);
		
		book2 = new Book("9788183331630", "Let Us C 13th Edition", Arrays.asList("Yashavant Kanetkar"), "BPB PUBLICATIONS", 2012, 675, "BOOK_IMAGE");
		bookDao.addBook(book2);
		
		book3 = new Book("5489578142373", "My Java Book 11th Edition", Arrays.asList("John Doe"), "XYZ Pub", 2020, 1100, "BOOK_IMAGE");
	}

	@Test
	public void testGetAllBooks() throws Exception {
		int expectedSize = bookDao.getBookCount();
		List<Book> allBooks = bookDao.getAllBooks();
		assertEquals(expectedSize, allBooks.size());
	}

	@Test
	public void testGetBook() {
		Book bookReturned = bookDao.getBook(book1.getIsbn());
		assertEquals(book1, bookReturned);
	}

	@Test
	public void testAddBook() {
		String isbn = bookDao.addBook(book3);
		Book bookReturned = bookDao.getBook(isbn);
		assertEquals(book3, bookReturned);
	}

	@Test
	public void testDeleteBook() {
		String isbn = bookDao.deleteBook(book1);
		assertNull(bookDao.getBook(isbn));
	}
	
	@Test
	public void testDeleteAll() {
		bookDao.deleteAll();
		List<Book> allBooks = bookDao.getAllBooks();
		assertEquals(0, allBooks.size());
	}
}
