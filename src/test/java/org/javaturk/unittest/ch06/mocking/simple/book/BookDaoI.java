package org.javaturk.unittest.ch06.mocking.simple.book;

import java.util.List;

public interface BookDaoI {
	
	public List<Book> getAllBooks();

	public Book getBook(String isbn);

	public String addBook(Book book);

	public String deleteBook(Book book);
	
	public void deleteAll();
	
	public int getBookCount();

}
