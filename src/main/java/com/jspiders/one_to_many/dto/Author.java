package com.jspiders.one_to_many.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;

@Entity
public class Author {
	@Id
	private int author_id;
	private String name;
	private String email;
	private long contact;
	@OneToMany(mappedBy = "author")
//	@JoinTable(name="author_book",joinColumns = @JoinColumn(name="author_Id"),inverseJoinColumns = @JoinColumn(name="book_Id"))
	private List<Book>listofbook=new ArrayList<Book>();
	
	public int getAuthor_id() {
		return author_id;
	}
	public void setAuthor_id(int author_id) {
		this.author_id = author_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public List<Book> getListofbook() {
		return listofbook;
	}
	public void setListofbook(List<Book> listofbook) {
		this.listofbook = listofbook;
	}

}
