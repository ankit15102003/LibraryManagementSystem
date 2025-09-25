package com.Library.main;

import java.util.Scanner;

import com.entiti.Book;
import com.entiti.Library;
import com.entiti.User;

public class LibrarySystem {

	public static void main(String[] args) {
		Library library=new Library();
	                   while(true) {
	                	   System.out.println("___________ Library System______________");
	                       System.out.println("1. Add Book");
	                       System.out.println("2. Add User");
	                       System.out.println("3. Show Books");
	                       System.out.println("4. Show Users");
	                       System.out.println("5. Issue Book");
	                       System.out.println("6. Return Book");
	                   System.out.println("if enter ivalid choice then  you exit ");
	                   int choice;
	                   System.out.println("enter the choice");
	                           Scanner scanner=new Scanner(System.in);
	                   choice=scanner.nextInt();
	            switch (choice) {
	          
			     case 1:
	                    System.out.print("Enter Book ID: ");
	                         int bid = scanner.nextInt();
	                            System.out.print("Enter Book Title: ");
	                               String title = scanner.nextLine();
	                               System.out.print("Enter Author: ");
	                            String author = scanner.nextLine();
	                        library.addBook(new Book(bid, title, author, true));
	                    break;
			     case 2:
	            	   System.out.println("enter the user id ");
	            	   int id=scanner.nextInt();
	            	   System.out.println("enter the user name");
	            	    String name=scanner.next();
	            	    library.add_User(new User(id, name));
	            	
	            	break;
	                    case 3:
	                    	library.showAllBook();
	                    	break;
	                    	case 4:
	                    		library.showUser();
	                    		break;
	                    		case 5:
	                    			System.out.println("enter the book id ");
	                    			int bookID=scanner.nextInt();
	                    			System.out.println("enter the user id");
	                    			int userID=scanner.nextInt();
	                    			library.issueBook(bookID, userID);
	                    			break;
	                    	case 6:
	                    		System.out.println("enter the book id");
	                    		int BookId=scanner.nextInt();
	                    		library.returnBook(BookId);
	                    		break;
	                    		
	                    default:
	                    	System.out.println("invalid choice");
					}
	            
 
	                   }
	                
	}


}
