package org.javaturk.unittest.ch06.mocking.simple.book;

import java.util.*;

/**
 * API layer for persisting and retrieving the Book objects.
 */
public class BookDao implements BookDaoI {

	private Map<String, Book> db = new HashMap<>();

	public List<Book> getAllBooks() {
		Collection<Book> bookCollection = db.values();
		List<Book> books = new ArrayList<Book>();
		books.addAll(bookCollection);
		return books;
	}

	@Override
	public Book getBook(String isbn) {
		return db.get(isbn);
	}

	@Override
	public String addBook(Book book) {
		db.put(book.getIsbn(), book);
		return book.getIsbn();
	}

	@Override
	public String deleteBook(Book book) {
		db.remove(book.getIsbn());
		return book.getIsbn();
	}

	@Override
	public void deleteAll() {
		db.clear();
	}

	@Override
	public int getBookCount() {
		return db.size();
	}
}
