package com.LibraryManagement.LibraryManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.LibraryManagement.LibraryManagement.Model.Books;
import com.LibraryManagement.LibraryManagement.Service.HibernateService;



@Controller
public class MVCController {
	@Autowired
	HibernateService hservice;

	
	@GetMapping("/AvailableBooks")
	public ModelAndView AvailableBooks() {
		
	     
		List<Books> books=hservice.AvailableBooks();
		System.out.println(books.size());
		
		ModelAndView mv=new ModelAndView();
		mv.setViewName("booksList.jsp");
		mv.addObject("books",books);
		return mv;
		
		
		
		
	}
	


}
