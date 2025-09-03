package com.jspiders.one_to_many;

import java.util.List;

import com.jspiders.one_to_many.dao.AuthorDao;
import com.jspiders.one_to_many.dao.BookDao;
import com.jspiders.one_to_many.dto.Author;
import com.jspiders.one_to_many.dto.Book;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
    	
    	BookDao.findbidirectional(1);
    	
//    	AuthorDao.findAuthorBycustom(1);
//    	AuthorDao.insetAuthor(1, "yovel", "yovel@gmail.com", 9867056);
//    	AuthorDao.insetAuthor(2, "charles", "char@gmail.com", 9870056);
////    	AuthorDao.findAuthor(1);
//    	AuthorDao.updateAuthor(1);
//    	AuthorDao.deleteAuthor(2);
    	
//    	AuthorDao.findAuthor(1);
//    	AuthorDao.findAuthorBycustom(1);
    	
//    	BookDao.insert(1, "richdad", 538, "india", "bs236", 1);
//    	BookDao.insert(2, "richdad", 5345, "india", "bs236", 1);
//    	BookDao.insert(3, "power", 110, "india", "bs236", 2);
//    	BookDao.insert(4, "money", 115, "india", "bs236", 1);
//    	BookDao.insert(5, "richdad", 150, "india", "bs236", 2);
//    	BookDao.findbook(1);
//    	BookDao.updateBook(1);
//    	BookDao.deleteBook(1);
    	
    	
    /*	Author author=AuthorDao.findAuthorBycustom(1);
    	List<Book> listofBook=author.getListofbook();
    	for (Book book : listofBook) {
    		if(book.getPrice()>=100) {
    			System.out.println(book.getBookid());
    			System.out.println(book.getBookname());
    			System.out.println(book.getIsbnId());
    			System.out.println(book.getPublisher());
    		}
			
		}*/
    }
}
