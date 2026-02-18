package com.servlet;

import java.io.IOException;

import com.beans.AdminBean;
import com.dao.AdminLoginDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		{
			  String s1 = request.getParameter("aName");
			  String s2 = request.getParameter("aPass");
			  
			  AdminBean ab = new AdminLoginDao().adminLogin(s1, s2);
			  
			  if(ab!=null) {
				  Cookie c = new Cookie("fname",ab.getaFName());
				  response.addCookie(c);
			  }
		}
	}

}
