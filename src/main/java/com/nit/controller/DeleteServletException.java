package com.nit.controller;

import java.io.IOException;


import com.nit.dao.Studentdao;
import com.nit.dto.Student;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/delete")
public class DeleteServletException  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)  {
		int id = Integer.parseInt(req.getParameter("id"));
		
		Studentdao dao = new Studentdao();
		dao.DeleteStudent(id);
		
		
		try {
			resp.sendRedirect("list");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
