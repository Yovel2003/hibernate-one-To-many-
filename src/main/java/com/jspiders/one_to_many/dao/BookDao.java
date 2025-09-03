package com.jspiders.one_to_many.dao;

import java.util.List;

import com.jspiders.one_to_many.dto.Author;
import com.jspiders.one_to_many.dto.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class BookDao {
	public static void insert(int bookid, String bookname, double price, String publisher, String isbnId,
			int author_id) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Author author = manager.find(Author.class, author_id);
		Book book = new Book();

		book.setBookid(bookid);
		book.setBookname(bookname);
		book.setPrice(price);
		book.setPublisher(publisher);
		book.setIsbnId(isbnId);
		book.setAuthor(author);

//		List<Book> listofbook = author.getListofbook();
//		listofbook.add(book);
//		author.setListofbook(listofbook);

		transaction.begin();
		manager.persist(book);
		transaction.commit();

	}

	public static void findbidirectional(int author_id) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();

		Author author2 = manager.find(Author.class, author_id);
		List<Book> listofbook = author2.getListofbook();

		for (Book book : listofbook) {
			System.out.println(book.getBookid());
			System.out.println(book.getBookname());

		}
	}

	public static void findbook(int bookid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();

		Book book = manager.find(Book.class, bookid);

		System.out.println(book.getBookid());
		System.out.println(book.getBookname());
		System.out.println(book.getPrice());
		System.out.println(book.getPublisher());
		System.out.println(book.getIsbnId());

	}

	public static void updateBook(int bookid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Book book = manager.find(Book.class, bookid);

		if (book != null) {
			transaction.begin();
			book.setPublisher("india");
			transaction.commit();

		} else {
			System.out.println("invalid id");
		}

	}

	public static void deleteBook(int bookid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Book book = manager.find(Book.class, bookid);

		if (book != null) {
			transaction.begin();
			manager.remove(book);
			transaction.commit();
		} else {
			System.out.println("invalid id");
		}

	}

}
