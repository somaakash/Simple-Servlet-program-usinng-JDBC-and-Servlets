package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class HomeServlet
 */
@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession();
		String username=(String) session.getAttribute("uname");
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h3> Welcome to Home page :"+session.getAttribute("username")+"</h3>");
		out.println("<h4>Hey User please select below Courses</h4>");
		out.println("<a href='java'>Java Full stack</a><br><br>");
		out.println("<a href='python'>Python Full stack</a><br><br>");
		out.println("<a href='logout'>Logout</a><br><br>");
	}
	}


