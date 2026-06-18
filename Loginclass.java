package sai;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Loginclass
{
	
	
	private String dburl="jdbc:mysql://localhost:3306/";
	private String dbname="root";
	private String dbpass="root";
	private String readquery="Select * from sai.signuplogin where fullname=? and password=?";
	
	public void loginAuthentication(String username,String userpassword,HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(dburl, dbname, dbpass);
			PreparedStatement pst=con.prepareStatement(readquery);
			pst.setString(1, username);
			pst.setString(2, userpassword);
			ResultSet data=pst.executeQuery();
			if(data.next())
			{
				RequestDispatcher reqdispatcher=req.getRequestDispatcher("/Home.html");
				reqdispatcher.forward(req, res);
			}
			else {
				RequestDispatcher reqdispatcher=req.getRequestDispatcher("/Signup.html");
				reqdispatcher.forward(req, res);
			}
			
			
			
			
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
		
		
		
		
		
		
		
		
			
		

}
