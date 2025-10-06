package com.my_webApp.project.ebook.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.my_webApp.project.ebook.dao.UserDao;
import com.my_webApp.project.ebook.dto.User;

/**
 * Servlet implementation class InsertUserDetails
 */
@WebServlet("/InsertUserDetails")
public class InsertUserDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InsertUserDetails() {
        super();
        // TODO Auto-generated constructor stub
    }
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			String name = request.getParameter("name");
			String email = request.getParameter("email");
			String password = request.getParameter("password");
			
			HttpSession session;
			
			UserDao dao = new UserDao();
			List<User> userList = dao.showUserByEmail(email);
			for(User user : userList) {
				if(user.getUserEmail().equals(email)) {
					session = request.getSession();
					session.setAttribute("alreadyExist", "email registered already...please login");
					response.sendRedirect("register.jsp");
					return;
				}
			}
			
			User user = new User(name, email, password);
			int rowCount = dao.insertUserDetails(user);
			
			
			if(rowCount>0) {
				
				session = request.getSession();
				session.setAttribute("reg-success", "Registration successfull...");
				response.sendRedirect("register.jsp");
			}
			else {
				
				session = request.getSession();
				session.setAttribute("reg-unSuccess", "Registration failed...");
				response.sendRedirect("register.jsp");
			}
	}

}
