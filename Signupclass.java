package sai;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Signupclass {
	private String dburl="jdbc:mysql://localhost:3306/";
	private String dbusername="root";
    private String dbuserpass="root";
    private String queryexe = "INSERT INTO sai.signuplogin(fullname, email, phno, gender, password) VALUES (?, ?, ?, ?, ?)";

	 
	public void SignupAuthentiction(String username,String usermail,long userph,String usergender,String userpassword,HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection(dburl, dbusername, dbuserpass);
			   
			PreparedStatement pst=con.prepareStatement(queryexe);
			
			pst.setString(1, username);
			pst.setString(2, usermail);
		    pst.setLong(3, userph);
		    pst.setString(4, usergender);
		    pst.setString(5, userpassword);
			
			int rst=pst.executeUpdate();
			con.close();
			pst.close();
			
			if(rst>0)
			{
				RequestDispatcher reqdispatcher=req.getRequestDispatcher("/Home.html");
				reqdispatcher.forward(req, res);
			}
				
			else
			{
				System.out.println("invalid data...!");
				
			}
				
			
			pst.close();
			con.close();
			
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
