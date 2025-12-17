package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

       
  

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//getting the parameter from the index.htmml
		String username=request.getParameter("uname");
		String password=request.getParameter("pwd");
		response.setContentType("text/html");
		
		//printing in browser
		PrintWriter out=response.getWriter();
		
		//establishing the connetion of jdbc
		try {
			//loading the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//connecct to jdbc
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/creden_tials","root","Soma@2003");
			//prepared statement
			PreparedStatement psmt=conn.prepareStatement("Select * from userdetails where username=? and password=?");
			psmt.setString(1, username);
			psmt.setString(2, password);
			ResultSet rs=psmt.executeQuery();
			
			if(rs.next()) {												//checks if the database returned a row or not
				HttpSession session = request.getSession(); //creating session
				session.setAttribute("username", username);		//storing data in session
				session.setAttribute("password", password);
				RequestDispatcher rd = request.getRequestDispatcher("home");		//connecting one servlet to another
				rd.forward(request, response);		//forwarding servlet
			}
			else {
				out.println("<h1 style='color:red'> Please Enter valid username and password</h1>");
				RequestDispatcher rd = request.getRequestDispatcher("/index.html");
				rd.include(request, response);
			}
		} catch (SQLException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		
		
		
		
		
	}



}
