package sai;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/Senderservlet")
public class Senderservlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String username=req.getParameter("username");
		String foodname=req.getParameter("foodname");
		String foodquantity=req.getParameter("foodquantity");
		String userlocation=req.getParameter("userlocation");
		String userdiscri=req.getParameter("userdiscri");
		new Senderclass().submitAuthentication(username, foodname, foodquantity, userlocation, userdiscri,req,res);
		
		
	}

}
