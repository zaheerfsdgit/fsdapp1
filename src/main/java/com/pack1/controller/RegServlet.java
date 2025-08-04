package com.pack1.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/regForm")
public class RegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public RegServlet() {
        super();
       
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().print("Hello SErverlet");
		
		String username = request.getParameter("uname");
		String email = request.getParameter("emailid");
		String phone = request.getParameter("phone");
		String password = request.getParameter("pwd");
		
		response.getWriter().print("\n\t"+username+" "+email+" "+phone+" "+password);
		
		
		System.out.println(username+" "+email+" "+phone+" "+password);
		
		
		
	}

}
