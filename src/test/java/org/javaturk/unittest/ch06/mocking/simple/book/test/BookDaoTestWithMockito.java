package org.javaturk.unittest.ch06.mocking.simple.book.test;

import org.javaturk.unittest.ch06.mocking.simple.book.Book;
import org.javaturk.unittest.ch06.mocking.simple.book.BookDao;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BookDaoTestWithMockito {

	private static BookDao mockedBookDao;
	private static Book book1;
	private static Book book2;
	private static Book book3;

	@BeforeClass
	public static void setUp() {
		mockedBookDao = mock(BookDao.class);
		book1 = new Book("8131721019", "Compilers Principles", Arrays.asList("D. Jeffrey Ulman", "Ravi Sethi", "Alfred V. Aho", "Monica S. Lam"),
				"Pearson Education Singapore Pte Ltd", 2008, 1009, "BOOK_IMAGE");

		book2 = new Book("9788183331630", "Let Us C 13th Edition", Arrays.asList("Yashavant Kanetkar"), "BPB PUBLICATIONS", 2012, 675, "BOOK_IMAGE");

		when(mockedBookDao.addBook(any())).thenReturn("12345678910");
		when(mockedBookDao.getAllBooks()).thenReturn(Arrays.asList(book1, book2));
		when(mockedBookDao.getBook("8131721019")).thenReturn(book1);
		doNothing().when(mockedBookDao).deleteAll();
//		when(mockedBookDao.getAllBooks()).thenReturn(new ArrayList());
		book3 = new Book("5489578142373", "My Java Book 11th Edition", Arrays.asList("John Doe"), "XYZ Pub", 2020, 1100, "BOOK_IMAGE");
	}

//	@Test
//	public void testGetAllBooks() throws Exception {
//		List<Book> allBooks = mockedBookDao.getAllBooks();
//		assertEquals(2, allBooks.size());
//		Book myBook = allBooks.get(0);
//		assertEquals("8131721019", myBook.getIsbn());
//		assertEquals("Compilers Principles", myBook.getTitle());
//		assertEquals(4, myBook.getAuthors().size());
//		assertEquals((Integer) 2008, myBook.getYearOfPublication());
//		assertEquals((Integer) 1009, myBook.getNumberOfPages());
//		assertEquals("Pearson Education Singapore Pte Ltd", myBook.getPublication());
//		assertEquals("BOOK_IMAGE", myBook.getImage());
//	}
//
//	@Test
//	public void testGetBook() {
//
//		String isbn = "8131721019";
//
//		Book myBook = mockedBookDao.getBook(isbn);
//
//		assertNotNull(myBook);
//		assertEquals(isbn, myBook.getIsbn());
//		assertEquals("Compilers Principles", myBook.getTitle());
//		assertEquals(4, myBook.getAuthors().size());
//		assertEquals("Pearson Education Singapore Pte Ltd", myBook.getPublication());
//		assertEquals((Integer) 2008, myBook.getYearOfPublication());
//		assertEquals((Integer) 1009, myBook.getNumberOfPages());
//
//	}
//
//	@Test
//	public void testAddBook() {
//		String isbn = mockedBookDao.addBook(book1);
//		assertNotNull(isbn);
//		assertEquals(book1.getIsbn(), isbn);
//	}
//	
//	@Test
//	public void testDeleteAll() {
//		mockedBookDao.deleteAll();
////		assertEquals(0, mockedBookDao.getAllBooks().size());
//	}
	
	@Test
	public void testGetAllBooks() throws Exception {
		int expectedSize = mockedBookDao.getBookCount();
		List<Book> allBooks = mockedBookDao.getAllBooks();
		assertEquals(expectedSize, allBooks.size());
	}

	@Test
	public void testGetBook() {
		Book bookReturned = mockedBookDao.getBook(book1.getIsbn());
		assertEquals(book1, bookReturned);
	}

	@Test
	public void testAddBook() {
		String isbn = mockedBookDao.addBook(book3);
		Book bookReturned = mockedBookDao.getBook(isbn);
		assertEquals(book3, bookReturned);
	}

	@Test
	public void testDeleteBook() {
		String isbn = mockedBookDao.deleteBook(book1);
		assertNull(mockedBookDao.getBook(isbn));
	}
	
	@Test
	public void testDeleteAll() {
		mockedBookDao.deleteAll();
		List<Book> allBooks = mockedBookDao.getAllBooks();
		assertEquals(0, allBooks.size());
	}
}
