package com.LibraryManagement.LibraryManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.LibraryManagement.LibraryManagement.Model.BookItems;
import com.LibraryManagement.LibraryManagement.Model.Books;
import com.LibraryManagement.LibraryManagement.Model.Booksmenu;
import com.LibraryManagement.LibraryManagement.Model.IssueBook;
import com.LibraryManagement.LibraryManagement.Model.Login;
import com.LibraryManagement.LibraryManagement.Model.Racks;
import com.LibraryManagement.LibraryManagement.Model.StudentsData;
import com.LibraryManagement.LibraryManagement.Service.HibernateService;
import com.LibraryManagement.LibraryManagement.Service.LibraryManagementService;




@CrossOrigin(origins = "*")

@RestController
public class LibraryController {
	@Autowired
	LibraryManagementService service;
	
	
    //-----------------Login--------------------------	

	@PostMapping("/login")
	public ModelAndView login(@ModelAttribute Login loginpage) {
	    String role = service.userLoginService(loginpage);

	    if (role != null) {
	        return new ModelAndView("redirect:/Homepage2.jsp");
	    } else {
	        ModelAndView mv = new ModelAndView("redirect:/login.jsp");
	        mv.addObject("error", "Invalid role not allowed");
	        return mv;
	    }
	}
	


	
    //-----------------ADD_Employee--------------------------	

	@PostMapping("/add_employee")
	public ModelAndView add_employee(@ModelAttribute Login singinpage){
	 boolean status=service.signinService(singinpage);
	 if(status) {
		 return new ModelAndView("redirect:/Home.jsp");
	 }else {
		 ModelAndView mv =new ModelAndView("AddEmployee.jsp");
		 mv.addObject("error","Invalid Employee Data");
		 return mv;
	 }
		
	}
	
	
    //-----------------Forward_Password--------------------------	

	@PostMapping("/forward_password")
	public ModelAndView forward_password(@ModelAttribute Login forward) {
		//int pass=service.forwardpasswordservice(forward);
		return new ModelAndView("redirect:/Home.jsp");
	}

	
    //-----------------ADD_Student--------------------------	

	@PostMapping("/add_student")
	public String add_student(@ModelAttribute StudentsData studata){
	  int data	= service.addStudentDataService(studata);
	  if(data>0) {
		  return " Added The Student Data successfully";
	  }
	  return "Invalid Student Data";
		
		
	}
	
    //----------------Remove_Student--------------------------	

	@PostMapping("/remove_student")
	public String remove_student(@ModelAttribute StudentsData studata){
	  int data	= service.removeStudentDataService(studata);
	  if(data>0) {
		  return " Removed The "+studata.getStudent_Name() + "   Data Successfully";
	  }
	  return "Invalid Student Data";
		
		
	}
	


	
	
	
    //-----------------ADD_Book--------------------------	

	@PostMapping("/add-book")
	public ResponseEntity<String> addbook(@ModelAttribute BookItems book) {
		
        boolean added = service.addBookservice(book);
        return added ? ResponseEntity.ok( book.getBook_Name()+" Book added Successfully") : ResponseEntity.badRequest().body("Invalid category");
		
		
	}
	
    //-----------------Issue_Book--------------------------	

	@PostMapping("/issue-book")
    public ResponseEntity<String> issueBook(@ModelAttribute IssueBook ibook) {
        String msg = service.issuebook(ibook);
        return ResponseEntity.ok(msg);
	
		
	}
	    
	@GetMapping("/issue_book_details")
	public ModelAndView issue_book_details() {
		List<Books> book = service.issuebookdetailservice();
	    ModelAndView mv = new ModelAndView("Issuebook");
	    mv.addObject("book", book);
	    return mv;
	}  

	
	
	
	
	
    //-----------------Books_Menu--------------------------	

		@GetMapping("/books-menu")
	public ModelAndView books_Menu() {
	    List<Booksmenu> books = service.booksmenuservie();
	    ModelAndView mv = new ModelAndView("Booksmenu");
	    mv.addObject("books", books);
	    return mv;
	}  
		
		
	   //-----------------Student_List--------------------------	

	
	@GetMapping("/student_list")
	public ModelAndView student_list() {
		List<StudentsData> studata = service.viewstudendata();
	    ModelAndView mv = new ModelAndView("StudentData");
	    mv.addObject("studata", studata);
	    return mv;
	}  
	
	
    //-----------------Department_List--------------------------	

		
	@GetMapping("/department_list")
	public ModelAndView department_list() {
		List<Racks> rack = service.departmentservice();
	    ModelAndView mv = new ModelAndView("Racks");
	    mv.addObject("rack", rack);
	    return mv;
	}  




    //-----------------Book_Availability--------------------------	

	
	@GetMapping("/book-availability")
	
	public String bookAvailability(@RequestParam("Book_ID") int bid) {
	    return service.bookAvailabilityService(bid);
	}
	
	
    //-----------------Return_Book--------------------------	

	@PostMapping("/return-book")
	public ResponseEntity<String> returnBook(@ModelAttribute IssueBook ibook) {
        return ResponseEntity.ok(
                service.returnBookService(ibook));	 
		
	}
	
	
	

	
	
	
	
	//Hibernate
	
	@Autowired
	HibernateService Hservice;
	
	@PostMapping("/Hibernateadd-book")
	public void Haddbook(@RequestBody BookItems book) {
		
		Hservice.HaddBookservice(book);
	}
	


}