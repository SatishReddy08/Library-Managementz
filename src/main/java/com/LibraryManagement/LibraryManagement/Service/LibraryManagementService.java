package com.LibraryManagement.LibraryManagement.Service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LibraryManagement.LibraryManagement.Model.BookItems;
import com.LibraryManagement.LibraryManagement.Model.Books;
import com.LibraryManagement.LibraryManagement.Model.Booksmenu;
import com.LibraryManagement.LibraryManagement.Model.IssueBook;
import com.LibraryManagement.LibraryManagement.Model.Login;
import com.LibraryManagement.LibraryManagement.Model.Racks;
import com.LibraryManagement.LibraryManagement.Model.StudentsData;
import com.LibraryManagement.LibraryManagement.Repository.LibraryManagementRepository;


@Service
public class LibraryManagementService {
	
	@Autowired
	LibraryManagementRepository repository;
	
	
    //-----------------Login--------------------------	

	public String userLoginService(Login loginpage) {
		String role=repository.validloginuserrepositor(loginpage.getEmail());
		boolean flag=repository.userLoginRepository(loginpage);
		
		Set<String> validRoles = Set.of("Admin", "Library Staff", "Teaching Staff");
		
		if(role==null ||!validRoles.contains(role)) {
			return null;
		}
		
		return flag?role :null;
	}
	
	
    //-----------------ADD_Employee--------------------------	

	public boolean signinService(Login singinpage) {
		
		boolean status=repository.signinrepository(singinpage);
		return status;
		
	}
	
	
    //-----------------Forward_Password--------------------------	

	public int forwardpasswordservice(Login forward) {
		int pass=repository.forwardpasswordrepository(forward);
		return pass;
	}
	
	
    //-----------------ADD_Student--------------------------	

	public int addStudentDataService(StudentsData studata) {
		return repository.addStudentDataRepository(studata);
		
	}
	
	
    //----------------Remove_Student--------------------------	

	public int  removeStudentDataService(StudentsData studata) {
		return repository.removeStudentDataRepository(studata);
		
	}
	
	
    //-----------------ADD_Book--------------------------	
	
	public boolean addBookservice(BookItems book) {
		
      int rackId=repository.getRackID(book.getDepartment());
	   
	   if(rackId==0) {

		     return false;

	   }
	    return repository.addBook(book, rackId) > 0;	
		
	}
	
	
    //-----------------Issue_Book--------------------------	

	public String issuebook(IssueBook ibook) {
		// valid student are not
		
      String Course=repository.getcourse(ibook.getStudentId());
      boolean flag=repository.bookAvailabilityRepository(ibook.getBookId());
      
     
      if (Course == null || Course.isEmpty()) {
    	  
    	  return "Invalid Student ID";

      }
    	  
      int maxBooks=repository.getNoOfBookCanBeIssued(Course);
      int issuedBooks=repository.getNoOfbooksIssued(ibook.getStudentId());
    	  System.out.println(maxBooks);
    	  System.out.println(issuedBooks);
      
    	  if(maxBooks<=issuedBooks) {
    		  return "Book issue limit exceeded";
    	  }
    		  if(flag) {
    		  int rus=repository.issueBook(ibook);
    		  if(rus==1) {
    			   return "Book_ID: "+ibook.getBookId()+" was issued to Student_ID :"+ibook.getStudentId();
    		      }
    		  
    		  }
    		  
    		 else {
    			  return "Book_Id: "+ibook.getBookId()+" is can not avalable";
    		  }
    		  
    		  
    	        return "Failed to issue book";

		
     }
	
	public List<Books> issuebookdetailservice() {
		return repository.IssuebookdetailsRepocity();
		
	}
	
	
    //-----------------Department_List--------------------------	

	public List<Racks> departmentservice() {
		return repository.departmentrepository();
	}
	
	
    //-----------------Books_Menu--------------------------	

	public List<Booksmenu> booksmenuservie() {
		return repository.booksmenurepository();
	}
	

	//-----------------Student_List--------------------------	

	public List<StudentsData> viewstudendata() {
		return repository.viewStudentDataRepository();
	}
	
	
    //-----------------Book_Availability--------------------------	
	
	public String bookAvailabilityService(int bid) {
		
		boolean flag=repository.bookAvailabilityRepository(bid);
		  return flag ?"Book " + bid + " is available" : "Book " + bid + " is not available";
		
			
	}
	
	
	//-----------------Return_Book--------------------------	

	public String returnBookService(IssueBook ibook) {
		 int noOfDaysSinceIssue=repository.getNoOfbooksIssued(ibook.getBookId());
		 //get the number of Days student can keep thee book
		 
		 int NoOfDaysCanKeepABook=repository.getNoOfDaysCanKeepABook(ibook.getStudentId());
		 float fine=0.0f;
		 int noOfDays=noOfDaysSinceIssue-NoOfDaysCanKeepABook;
		 if(noOfDays>0) {
			 fine=noOfDays*5f;
		 }
		 
		 repository.ReturnBookRepository(ibook.getBookId());
		 String msg="Book__ID: "+ibook.getBookId()+" was returned by Student_ID:"+ibook.getStudentId();
			msg = msg + "\n Fine for the returned book is "+fine;
			return msg;

		 
	}
	
	
	
	

}




