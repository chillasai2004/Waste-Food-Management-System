package sai;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Signupservelet")
public class Signupservelet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		String username=req.getParameter("username");
		String usermail=req.getParameter("usermail");
		String userphno=req.getParameter("usertel");
		long userph = Long.parseLong(userphno);
		String usergender=req.getParameter("usergender");
		String userpassword=req.getParameter("userpass");
		 new Signupclass().SignupAuthentiction(username, usermail, userph, usergender, userpassword,req,res);
		
		
		
		
		
		
	}

}
