package com.entiti;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book> books=new ArrayList<Book>();
	private List<User> users=new ArrayList<User>();
	
	public void add_User(User user) {
		users.add(user);
		System.out.println("User sucessfully added"+user);
		
	}
	public void showUser() {
		if (users.isEmpty()) {
			System.out.println("User's are not found");
		
		}
		else {
			for (User user:users) {
				System.out.println("_________All User's__________");
				System.out.println("User id is  :  "+user.getId());
				System.out.println("USer name is:  "+user.getName());
			}
		}
	}
	public void addBook(Book book) {
		books.add(book);
		System.out.println("book is added"+book);
		
	}
	
	    public void showAllBook() {
	    	if (books.isEmpty()) {
	    		System.out.println("book is not found");
				
			}
	    	else {
				for (Book book : books) {
					System.out.println("___________All Book's ___________");
					System.out.println(book);
				}
			}
	    	
	    }
	    public void issueBook(int bookId, int userId) {
	        Book book = findBook(bookId);
	        User user = findUser(userId);
	        if (book == null) {
	            System.out.println("Book not found.");
	            return;
	        }
	        if (user == null) {
	            System.out.println("User not found.");
	            return;
	        }
	        if (book.isIssued()) {
	            System.out.println("Book already issued.");
	        } else {
	            book.issue();
	            System.out.println("Book issued to " + user.getName());
	        }
	    }
	    
	    
	    

	    public void returnBook(int bookId) {
	        Book book = findBook(bookId);
	        if (book == null) {
	            System.out.println("Book not found.");
	            return;
	        }
	        if (!book.isIssued()) {
	            System.out.println("Book was not issued.");
	        } else {
	            book.returnBook();
	            System.out.println("Book returned successfully.");
	        }
	    }

	    private Book findBook(int id) {
	        for (Book b : books) {
	        if (b.getId() == id) return b;
	        }
	        return null;
	    }

	    private User findUser(int id) {
	        for (User u : users) if (u.getId() == id) return u;
	        return null;
	    }
		
}
