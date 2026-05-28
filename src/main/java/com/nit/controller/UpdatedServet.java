package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;



import com.nit.dao.Studentdao;
import com.nit.dto.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/update")



public class UpdatedServet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String branch = req.getParameter("branch");
		
		Student s = new Student();
		s.setId(id);
		s.setName(name);
		s.setEmail(email);
		s.setBranch(branch);
		
		Studentdao dao = new Studentdao();
		try {
			dao.updateStudent(s);
			resp.sendRedirect("list");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
