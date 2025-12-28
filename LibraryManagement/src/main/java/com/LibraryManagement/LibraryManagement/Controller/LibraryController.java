package com.LibraryManagement.LibraryManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.LibraryManagement.LibraryManagement.Model.BookItems;
import com.LibraryManagement.LibraryManagement.Model.Booksmenu;
import com.LibraryManagement.LibraryManagement.Model.IssueBook;
import com.LibraryManagement.LibraryManagement.Model.Login;
import com.LibraryManagement.LibraryManagement.Model.StudentsData;
import com.LibraryManagement.LibraryManagement.Service.HibernateService;
import com.LibraryManagement.LibraryManagement.Service.LibraryManagementService;




@CrossOrigin(origins = "*")

@RestController
public class LibraryController {
	@Autowired
	LibraryManagementService service;
	
	
	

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


	@PostMapping("/forward_password")
	public ModelAndView forward_password(@ModelAttribute Login forward) {
		int pass=service.forwardpasswordservice(forward);
		return new ModelAndView("redirect:/Home.jsp");
	}

	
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
	
	@PostMapping("/add_student")
	public String add_student(@ModelAttribute StudentsData studata){
	  int data	= service.addStudentDataService(studata);
	  if(data>0) {
		  return " Add The Student Data successfully";
	  }
	  return "Invalid Student Data";
		
		
	}
	
	
	@PostMapping("/remove_student")
	public String remove_student(@ModelAttribute StudentsData studata){
	  int data	= service.removeStudentDataService(studata);
	  if(data>0) {
		  return " remove_student The Student Data successfully";
	  }
	  return "Invalid Student Data";
		
		
	}
	


	
	
	
	
	@PostMapping("/add-book")
	public ResponseEntity<String> addbook(@ModelAttribute BookItems book) {
		
        boolean added = service.addBookservice(book);
        return added ? ResponseEntity.ok("Book added successfully") : ResponseEntity.badRequest().body("Invalid category");
		
		
	}
	
	@PostMapping("/issue-book")
    public ResponseEntity<String> issueBook(@ModelAttribute IssueBook ibook) {
        String msg = service.issuebook(ibook);
        return ResponseEntity.ok(msg);
	
		
	}
		@GetMapping("/books-menu")
	public ModelAndView books_Menu() {
	    List<Booksmenu> books = service.booksmenuservie();
	    ModelAndView mv = new ModelAndView("Booksmenu");
	    mv.addObject("books", books);
	    return mv;
	}  
	
	@GetMapping("/student_list")
	public ModelAndView student_list() {
		List<StudentsData> studata = service.viewstudendata();
	    ModelAndView mv = new ModelAndView("StudentData");
	    mv.addObject("studata", studata);
	    return mv;
	}  
		
	




	
	@GetMapping("/book-availability")
	
	public String bookAvailability(@RequestParam("Book_ID") int bid) {
	    return service.bookAvailabilityService(bid);
	}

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