package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;


import com.nit.dao.Studentdao;
import com.nit.dto.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class EditStudentServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		Studentdao dao =  new Studentdao();
		try 
		{
			Student st = dao.getStudentById(id);
			req.setAttribute("student", st);
			
			RequestDispatcher rd = req.getRequestDispatcher("edit-student.jsp");
			rd.forward(req, resp);
		} 
		catch (ClassNotFoundException | SQLException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
