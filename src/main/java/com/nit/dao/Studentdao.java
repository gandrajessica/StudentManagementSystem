package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.nit.dto.Student;
import com.nit.util.db_util;

public class Studentdao {
	
//	1.save student;
	
	public void addstudent(Student s) {
	String query="insert into student(Name,Email,Branch) values(?,?,?)";
	try {
	Connection conn	=db_util.getConnection();
	PreparedStatement ps=conn.prepareStatement(query);
		ps.setString(1, s.getName());
		ps.setString(2, s.getEmail());
		ps.setString(3, s.getBranch());
		
		ps.executeUpdate();
	}
	
	catch(Exception e) {
		e.printStackTrace();
	}
	
	}
	//2.updateStudent
	
	public void updateStudent(Student s) throws ClassNotFoundException,SQLException 
	{
		String query=" update student set name=?, email=?,branch=? where id=?";
		Connection conn= db_util.getConnection();
		PreparedStatement ps=conn.prepareStatement(query);
		
		ps.setString(1, s.getName());
		ps.setString(2, s.getEmail());
		ps.setString(3, s.getBranch());
		ps.setInt(4, s.getId());
		
		ps.executeUpdate();
		
		
	}
	
//	3.deleteStudent
	
	public void DeleteStudent(int id) {
		String query=" delete from student where id=?";
		try {
			Connection conn= db_util.getConnection();
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setInt(1, id);
			
			ps.executeUpdate();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
			
	public List<Student> getAllStudent() throws ClassNotFoundException, SQLException {
		
		List<Student>list=new ArrayList<Student>();
		String query="select * from student";
		Connection conn= db_util.getConnection();
		PreparedStatement ps=conn.prepareStatement(query);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			Student s=new Student();
			s.setId(rs.getInt(1));
			s.setName(rs.getString(2));
			s.setEmail(rs.getString(3));
			s.setBranch(rs.getString(4));
			
			list.add(s);
		}
		return list;
	}	
		
		public Student getStudentById(int id) throws ClassNotFoundException, SQLException {
			String query="select * from student where id= ?";
			Connection conn= db_util.getConnection();
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setInt(1, id);
				ResultSet rs=ps.executeQuery();
				Student s=new Student();
			while(rs.next()) {
				
				s.setId(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setBranch(rs.getString(4));
				
				
			}
			return s;
			
	}
}

