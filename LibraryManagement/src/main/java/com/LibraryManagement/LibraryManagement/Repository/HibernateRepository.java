package com.LibraryManagement.LibraryManagement.Repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.LibraryManagement.LibraryManagement.Model.BookItems;
import com.LibraryManagement.LibraryManagement.Model.Books;


@Repository
public class HibernateRepository {
	public int getRackID(String category) {
		int rackId=0;

         Configuration con = new Configuration().configure();
		
		SessionFactory sf = con.buildSessionFactory();
		
		Session ses = sf.openSession();
		

		String squery="select Rack_Id from Racks where Department= ?";
		Query query=ses.createNativeQuery(squery);
		query.setParameter(1,category);

		rackId=(int)query.getSingleResult();
		ses.close();
		System.out.println(rackId);
		return rackId;
		
 
	}
	
	
public int addBook(BookItems book, int rackId) {
		
		int res=0;
		
	         Configuration con = new Configuration().configure();
	 		
	 		SessionFactory sf = con.buildSessionFactory();
	 		
	 		Session ses = sf.openSession();
	 		Transaction tx = ses.beginTransaction();
			String squery="insert into  books(Book_Name,Rack_ID,Student_ID,Issue_Date) values(?,?,0,null)";
			Query query=ses.createNativeQuery(squery);
		
			query.setParameter(1,book.getBook_Name());
			query.setParameter(2,rackId);
			
			res=(int)query.executeUpdate(); ;
  
			tx.commit();
			ses.close();
		return res;

}






    public List<Books> getAvailableBooks() {
    	  Configuration con = new Configuration().configure();
  		
  		SessionFactory sf = con.buildSessionFactory();
  		
  		Session ses = sf.openSession();
  		String sQuery="from Books where Student_ID= 0";
  		Query query=ses.createQuery(sQuery);
  		List<Books> books=query.list();
  		ses.close();
  		System.out.println(books.size());
  		return books;
  	
    	    
    	
    }



}
