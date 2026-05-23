package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.app.dao.StudentDAO;
import com.app.model.Student;

/**
 * Servlet implementation class TeacherServlet
 */
@WebServlet("/teacherServlet")
public class TeacherServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TeacherServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String prn = request.getParameter("txtPRN");
		String name = request.getParameter("txtName");

		int sub1 = Integer.parseInt(request.getParameter("txtSub1"));
		int sub2 = Integer.parseInt(request.getParameter("txtSub2"));
		int sub3 = Integer.parseInt(request.getParameter("txtSub3"));

		int total = sub1 + sub2 + sub3;
		double percentage = total / 3.0;

		Student s = new Student(prn,name,sub1,sub2,sub3,total,percentage);

		int status = StudentDAO.insertResult(s);
		if(status == 1) {
			response.getWriter().write(
			"<h2>Result Inserted Successfully</h2>");
		}
		else {
			response.getWriter().write(
			"<h2>Insertion Failed</h2>");
		}
	}
}
