package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;



import com.nit.dao.Studentdao;
import com.nit.dto.Student;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class AddStudentServlet extends HttpServlet {
	
	@Override
	protected void  doPost(HttpServletRequest req,HttpServletResponse resp) {
		
	String name=req.getParameter("name");
	String email=req.getParameter("email");
	String branch=req.getParameter("branch");
	
	Student s=new Student();
	s.setName(name);
	s.setEmail(email);
	s.setBranch(branch);
	
	
	Studentdao dao=new Studentdao();
	
	
	dao.addstudent(s);
	
	
	try {
		resp.sendRedirect("list");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

}
