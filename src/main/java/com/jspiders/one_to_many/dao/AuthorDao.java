package com.jspiders.one_to_many.dao;

import java.util.Iterator;
import java.util.List;

import com.jspiders.one_to_many.dto.Author;
import com.jspiders.one_to_many.dto.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AuthorDao {
	public static void insetAuthor(int author_id, String name, String email, long contact) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Author author = new Author();

		author.setAuthor_id(author_id);
		author.setName(name);
		author.setEmail(email);
		author.setContact(contact);
//		author.setListofbook(listofbook);

		transaction.begin();
		manager.persist(author);
		transaction.commit();
	}

	public static Author findAuthor(int author_id) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();

		Author author = manager.find(Author.class, author_id);
		List<Book> listofbook = author.getListofbook();

		for (Book book1 : listofbook) {
			System.out.println(book1.getBookname());
		}
		return author;

	}

	public static Author findAuthorBycustom(int authorid) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		
		Author author=manager.find(Author.class, authorid);
		if(author!=null) {
			return author;
		}else {
			throw new NullPointerException("give correct id");
		}
		
		
	}

	public static void updateAuthor(int author_id) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Author author = manager.find(Author.class, author_id);

		if (author != null) {
			transaction.begin();
			author.setName("john");
			transaction.commit();
		} else {
			System.out.println("invalid id");
		}

	}

	public static void deleteAuthor(int author_id) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Author author = manager.find(Author.class, author_id);
		Book book = new Book();

		if (author != null) {
			transaction.begin();
			manager.remove(author);
			manager.remove(book);
			transaction.commit();
			manager.remove(author);
		} else {
			System.out.println("invalid id");
		}

	}

}
