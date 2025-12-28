package com.LibraryManagement.LibraryManagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LibraryManagement.LibraryManagement.Model.BookItems;
import com.LibraryManagement.LibraryManagement.Model.Books;
import com.LibraryManagement.LibraryManagement.Repository.HibernateRepository;

@Service
public class HibernateService {
	@Autowired
	HibernateRepository Hrepository;
	


	public void HaddBookservice(BookItems book) {
		
		 int rackId=Hrepository.getRackID(book.getDepartment());
		  if(rackId==0) {
			   System.out.println("improper category");
		   }
		 else {
			   int res=Hrepository.addBook(book,rackId);
			   if(res>0) {
					   System.out.println("Book save successfully");		   
					   }
			   else {
				   System.out.println("Couldent save book");
			   }
		   }
		

		
	}
	
	
         public List<Books> AvailableBooks() {
		
		return Hrepository.getAvailableBooks();
	
	
		
	}
	


}
