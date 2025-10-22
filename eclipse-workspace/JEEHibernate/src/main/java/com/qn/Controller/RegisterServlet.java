package com.qn.Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.qn.DAOImpl.StudentDAOImpl;
import com.qn.entity.Student;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private int status;

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String password = req.getParameter("pass");
		String Confirmpassword = req.getParameter("cpass");
		
		if(password.equals(Confirmpassword)) {
			String name = req.getParameter("name");
			String Email= req.getParameter("email");
			String Mobile = req.getParameter("mobile");
			String Address = req.getParameter("address");
			
			Student s =new Student(name,Email,Mobile,Address,password);
			
			StudentDAOImpl sdaoi=new StudentDAOImpl();
			status =sdaoi.add(s);
			
			if(status!=0) {
				resp.sendRedirect("success.html");
			}
			else {
				resp.sendRedirect("failure.html");
			}
		}
		else {
			resp.sendRedirect("Wrong.html");
		}
	}

}
