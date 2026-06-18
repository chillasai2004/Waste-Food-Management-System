package sai;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Senderclass {

	private String dburl="jdbc:mysql://localhost:3306/";
	private String dbusername="root";
    private String dbuserpass="root";
    private String queryexe = "INSERT INTO sai.submitreceiver(name, foodname, foodquantity, location,discription) VALUES (?, ?, ?, ?, ?)";

	
	public void submitAuthentication(String username,String foodname,String foodquantity,String userlocation,String userdiscri,HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection(dburl, dbusername, dbuserpass);
			   
			PreparedStatement pst=con.prepareStatement(queryexe);
			
			pst.setString(1, username);
			pst.setString(2, foodname);
		    pst.setString(3, foodquantity);
		    pst.setString(4, userlocation);
		    pst.setString(5, userdiscri);
			
			int rt=pst.executeUpdate();
			con.close();
			pst.close();
			if(rt>0)
			{
				RequestDispatcher reqdispatcher=req.getRequestDispatcher("/Home.html");
				reqdispatcher.forward(req, res);
			}
				
			else
			{
				System.out.println("invalid data...!");
				
			}
			
		}
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	}
	}
}
			
		

	
	
			
		
	


