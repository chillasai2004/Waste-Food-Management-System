package sai;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Loginservelet")
public class Loginservelet extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		
		String username=req.getParameter("username");
		String userpassword=req.getParameter("userpass");
		 new Loginclass().loginAuthentication(username,userpassword,req,res);
		
		
		
		
	}

}
