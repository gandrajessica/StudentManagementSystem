package com.nit.controller;



import com.nit.dao.Studentdao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/list")
public class ListStudentServlet  extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp){
		Studentdao dao=new Studentdao();
		
		try {
			req.setAttribute("list",dao.getAllStudent());
			RequestDispatcher rd=req.getRequestDispatcher("list-student.jsp");
			rd.forward(req, resp);
		
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
