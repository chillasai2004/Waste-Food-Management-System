<%@ page import="java.sql.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Food List</title>
    <style>
        body {
            margin: 0;
            font-family: 'Segoe UI', sans-serif;
            background-image: url('https://images.unsplash.com/photo-1606788075760-b92c33c07e6e');
            background-size: cover;
            background-position: center;
            color: #333;
        }

        .container {
            width: 90%;
            max-width: 1000px;
            margin: 50px auto;
            background: rgba(255, 255, 255, 0.95);
            border-radius: 20px;
            padding: 30px;
            box-shadow: 0 0 15px rgba(0,0,0,0.3);
        }

        h2 {
            text-align: center;
            color: #444;
        }

        .card {
            border: 1px solid #ccc;
            border-radius: 12px;
            padding: 20px;
            margin: 15px 0;
            background-color: #f9f9f9;
            transition: transform 0.3s ease;
        }

        .card:hover {
            transform: scale(1.02);
            background-color: #e6ffe6;
        }

        .card h3 {
            margin-top: 0;
            color: #2c3e50;
        }

        .card p {
            margin: 5px 0;
        }

        .claim-btn {
            padding: 10px 20px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 8px;
            cursor: pointer;
        }

        .claim-btn:hover {
            background-color: #218838;
        }

        form {
            margin-top: 10px;
        }

        @media (max-width: 600px) {
            .container {
                padding: 15px;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Available Food From Senders</h2>
        <%
            String dburl = "jdbc:mysql://localhost:3306/sai";
            String dbusername = "root";
            String dbpassword = "root";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(dburl, dbusername, dbpassword);
                Statement stmt = conn.createStatement();
                String sql = "SELECT * FROM submitreceiver";
                ResultSet rs = stmt.executeQuery(sql);

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String fdname = rs.getString("foodname");
                    int fdquantity = rs.getInt("foodquantity");
                    String loc = rs.getString("location");
                    String des = rs.getString("discription");
        %>
        <div class="card">
            <h3>Donor: <%= name %></h3>
            <p><strong>Food Name:</strong> <%= fdname %></p>
            <p><strong>Quantity:</strong> <%= fdquantity %></p>
            <p><strong>Location:</strong> <%= loc %></p>
            <p><strong>Description:</strong> <%= des %></p>

            <form method="post" action="claim.jsp">
                <input type="hidden" name="id" value="<%= id %>">
                <button type="submit" class="claim-btn">Claim</button>
                
            </form>
        </div>
        <%
                }

                rs.close();
                stmt.close();
                conn.close();
            } catch (Exception e) {
        %>
            <p style="color: red;">Error: <%= e.getMessage() %></p>
        <%
            }
        %>
    </div>
</body>
</html>
