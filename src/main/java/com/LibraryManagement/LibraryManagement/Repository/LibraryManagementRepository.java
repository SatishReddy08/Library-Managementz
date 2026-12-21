package com.LibraryManagement.LibraryManagement.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.LibraryManagement.LibraryManagement.Model.BookItems;
import com.LibraryManagement.LibraryManagement.Model.Books;
import com.LibraryManagement.LibraryManagement.Model.Booksmenu;
import com.LibraryManagement.LibraryManagement.Model.IssueBook;
import com.LibraryManagement.LibraryManagement.Model.Login;
import com.LibraryManagement.LibraryManagement.Model.Racks;
import com.LibraryManagement.LibraryManagement.Model.StudentsData;
import com.LibraryManagement.LibraryManagement.Utilities.UtilityFunctions;



@Repository
public class LibraryManagementRepository {
	@Autowired
	UtilityFunctions utilities;
	
	
    //-----------------Login--------------------------	

	public String validloginuserrepositor(String email) {
		String role="";
		try {
			Connection con=utilities.getConnection();
			String query="select Role from Login where Email=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,email);
		
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				role=rs.getString(1);
			}
              con.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		return role;
		

		}
	
	
	public boolean userLoginRepository(Login loginpage) {
		boolean flag=false;
		try {
			Connection con= utilities.getConnection();
			String query="select Email from Login where  Password=?;";
			PreparedStatement pst=con.prepareStatement(query);
		    pst.setString(1,loginpage.getPassword());
		   
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				flag=true;
			}
			
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		return flag;
		

	}
	
	
    //-----------------ADD_Employee--------------------------	

	public boolean signinrepository(Login signinpage) {
	    boolean status = false;

	    try {
	        Connection con = utilities.getConnection();
	        String query = "insert into login (User_Name, Role,Email,Password) VALUES (?,?, ?, ?)";

	        PreparedStatement pst = con.prepareStatement(query);
	        pst.setString(1, signinpage.getUser_name());
	        pst.setString(2, signinpage.getRole());
	        pst.setString(3,signinpage.getEmail());
	        pst.setString(4, signinpage.getPassword());

	        int rows = pst.executeUpdate();
	        status = rows > 0;

	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
    //-----------------Forward_Password--------------------------	

	public int forwardpasswordrepository(Login forward) {
		int pass=0;
		try {
			Connection con=utilities.getConnection();
			String query="update Login set Password=? where Email=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,forward.getPassword());
			pst.setString(2,forward.getEmail());
		    pass=pst.executeUpdate();
			
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return pass;
		
	}
	
	
    //-----------------ADD_Student--------------------------	

	public int addStudentDataRepository(StudentsData studata) {
		int data=0;
		try {
			Connection con=utilities.getConnection();
			String query="insert into studentinfo (Student_Name,Email,Course,Year) values(?,?,?,?)";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,studata.getStudent_Name());
			pst.setString(2,studata.getEmail());
			pst.setString(3,studata.getCourse());
			pst.setInt(4,studata.getYear());
			data=pst.executeUpdate();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return data;
	}
	
	
    //----------------Remove_Student--------------------------	

	public int removeStudentDataRepository(StudentsData studata) {
		int data=0;
		try {
			Connection con=utilities.getConnection();
			String query="delete  from studentinfo where Student_Name=? and Email=? and Course=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,studata.getStudent_Name());
			pst.setString(2,studata.getEmail());
			pst.setString(3,studata.getCourse());
			data=pst.executeUpdate();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return data;
	}


	
	

    //-----------------ADD_Book--------------------------	

	
	public int getRackID(String category) {
		
		
		int rackId=0;
		try { 
			Connection con= utilities.getConnection();
			String query="select Rack_ID from Racks where Department=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,category);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				rackId=rs.getInt(1);
			}
			con.close();	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rackId;
		
	}
	
	
	public int addBook(BookItems book, int rackId) {
		
		int res=0;
		try {
			Connection con= utilities.getConnection();
			String query="insert into  books(Book_Name,Rack_ID,Student_ID,Issue_Date) values(?,?,null,null)";
			PreparedStatement pst=con.prepareStatement(query);
		
			pst.setString(1,book.getBook_Name());
			pst.setInt(2,rackId);;
			res=pst.executeUpdate();
			
			con.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		

		return res;
	}
	   
	
	
    //-----------------Issue_Book--------------------------	

	public String getcourse(int Student_ID) {
		String Course=null;
		try {
			Connection con= utilities.getConnection();
			String query="select Course from studentinfo where Student_ID =?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, Student_ID);
			ResultSet re = pst.executeQuery();
			if (re.next()) {
			    Course = re.getString(1);
			    System.out.println("Found Course: '" + Course + "'");
			} else {
			    System.out.println("No record found for Student_ID = " + Student_ID);
			}

			con.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(Course);
		return Course;

	}
	
	public int getNoOfBookCanBeIssued(String course) {
		int noofBooks=0;
		try {
			Connection con= utilities.getConnection();
			
			String query="select No_Of_Books FROM Book_Criteria where Qualification=?" ;
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,course);
			
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				noofBooks=rs.getInt(1);
				
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
        return noofBooks;
		
	}
	
	
	public int getNoOfbooksIssued(int sid) {
		int noOfBooks = 0;

		try {
			Connection con= utilities.getConnection();
			String query="select count(Book_Name) from books where Student_ID=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, sid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				noOfBooks=rs.getInt(1);
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return noOfBooks;
	}
	
	
	public int issueBook(IssueBook ibook) {
		int rus=0;
		try {
			Connection con= utilities.getConnection();
			String query=" update  books set Student_ID=?,Issue_Date=curDate() where Book_ID=? ";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,ibook.getStudentId());
			pst.setInt(2,ibook.getBookId());
			rus=pst.executeUpdate();
			con.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
           return rus;
		
	}
	
	
	public  List<Books> IssuebookdetailsRepocity() {
		List<Books> list=new ArrayList<>();
		try {
			Connection con=utilities.getConnection();
			Statement st=con.createStatement();
			String query="select Book_ID,Book_Name,Student_ID from books where Student_ID is not null";
			ResultSet rs=st.executeQuery(query);
			while(rs.next()) {
				Books book=new Books();
				book.setBook_ID(rs.getInt("Book_ID"));
				book.setBook_Name(rs.getString("Book_Name"));
				book.setStudent_ID(rs.getInt("Student_ID"));
				
				list.add(book);
				
			}
			con.close();
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	
	
	//-----------------Student_List--------------------------	

	public  List<StudentsData> viewStudentDataRepository() {
		List<StudentsData> list=new ArrayList<>();
		try {
			Connection con=utilities.getConnection();
			Statement st=con.createStatement();
			String query="select * from studentinfo";
			ResultSet rs=st.executeQuery(query);
			while(rs.next()) {
				StudentsData studata=new StudentsData();
				studata.setStudent_Id(rs.getInt("student_Id"));
				studata.setStudent_Name(rs.getString("student_Name"));
				studata.setEmail(rs.getString("email"));
				studata.setCourse(rs.getString("course"));
				studata.setYear(rs.getInt("year"));
				
				list.add(studata);
				
			}
			con.close();
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
    //-----------------Department_List--------------------------	

	public List<Racks> departmentrepository() {
		List<Racks> list=new ArrayList<>();
		try {
			Connection con=utilities.getConnection();
			Statement st=con.createStatement();
			String query="select * from Racks";
			ResultSet rs=st.executeQuery(query);
			while(rs.next()) {
				Racks re=new Racks();
				re.setRack_ID(rs.getInt("Rack_ID"));
				re.setDepartment(rs.getString("Department"));
				
				list.add(re);
			}
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	
    //-----------------Books_Menu--------------------------	

	public List<Booksmenu> booksmenurepository() {
		List<Booksmenu> list=new ArrayList<>();
		try {
			Connection con=utilities.getConnection();
			Statement st=con.createStatement();
			String query="select Book_ID,Book_Name,Rack_ID  from books";
			//String query="select Book_ID,Book_Name,Rack_ID from books where Student_ID IS Null AND Issue_Date IS Null ";
			ResultSet rs=st.executeQuery(query);
			while(rs.next()) {
				Booksmenu book=new Booksmenu();
				book.setBook_ID(rs.getInt("Book_ID"));;
				book.setBook_Name(rs.getString("Book_Name"));
				book.setRack_ID(rs.getInt("Rack_ID"));
				
				list.add(book);
			}
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	
	
    //-----------------Book_Availability--------------------------	
	
	public boolean bookAvailabilityRepository(int bid) {
		boolean flag=false;
		try {
			Connection con= utilities.getConnection();
			String query="select * from books where Student_ID is null and Book_ID=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, bid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				
			flag=true;
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}
	
    //-----------------Return_Book--------------------------	

	public int getnoOfDaysSinceIssued(int bid) {
		int noOfDaysSinceIssued=0;
		try {
			Connection con= utilities.getConnection();
			String query="SELECT DATEDIFF(SYSDATE(), Issue_Date) AS days FROM books WHERE Book_ID =?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,bid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				noOfDaysSinceIssued=rs.getInt(1);
			}
			
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
           return noOfDaysSinceIssued;
		
	}
	
	
	public int getNoOfDaysCanKeepABook(int sid) {
		int NoOfDaysCanKeepABook=0;
		try {
			Connection con= utilities.getConnection();
			
	String query=" select No_Of_Days from Book_Criteria bc inner join studentinfo si on bc.Qualification=si.Course where Student_ID=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,sid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				NoOfDaysCanKeepABook=rs.getInt(1);
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return NoOfDaysCanKeepABook;
	}
	
	

	public int ReturnBookRepository(int bid) {
		int res=0;
		try {
			Connection con= utilities.getConnection();
			
			String query="update books set Student_ID=null, Issue_Date=null where Book_ID=?";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1,bid);
			res=pst.executeUpdate();
			con.close();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
       return res;
	}


}
