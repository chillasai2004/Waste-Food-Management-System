<%@ page import="java.sql.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String dburl = "jdbc:mysql://localhost:3306/sai";
    String dbusername = "root";
    String dbpassword = "root";

    int id = Integer.parseInt(request.getParameter("id"));

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(dburl, dbusername, dbpassword);
        PreparedStatement ps = conn.prepareStatement("DELETE FROM submitreceiver WHERE id = ?");
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        ps.close();
        conn.close();

        if (rows > 0) {
%>
            <script>
                alert("Food item claimed successfully!");
                window.location = "receiver.jsp";
            </script>
<%
        } else {
%>
            <p style="color:red;">Error: Could not delete the record.</p>
<%
        }
    } catch (Exception e) {
%>
    <p style="color:red;">Error: <%= e.getMessage() %></p>
<%
    }
%>
