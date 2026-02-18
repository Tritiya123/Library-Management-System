package com.servlet;

import java.io.IOException;

import com.beans.AdminBean;
import com.dao.AdminRegisterDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet({"/RegisterServlet","/reg"})
public class RegisterServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		{
		  String s1 = request.getParameter("aName");
		  String s2 = request.getParameter("aPass");
		  String s3 = request.getParameter("aFName");
		  String s4 = request.getParameter("aLName");
		  String s5 = request.getParameter("aMailId");
		  String s6 = request.getParameter("aPhNo");
		  
		  AdminBean ab = new AdminBean(s1, s2, s3, s4, s5, s6);
		  AdminRegisterDao ado = new AdminRegisterDao();
		  int k = ado.adminRegister(ab);
		  if(k>0)
		  {
			  request.setAttribute("msg", "Registration successfull");
			request.getRequestDispatcher("Registersuccess.jsp").forward(request, response);
		  }
		  
		  else {
			  request.setAttribute("msg", "Registration Failed");
			  request.getRequestDispatcher("Failed.jsp").forward(request, response);
			  
			  }
		  }
		
		
	}

}
