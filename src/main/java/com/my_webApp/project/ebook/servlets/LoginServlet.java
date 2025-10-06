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
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		UserDao dao = new UserDao();
		List<User> userList = dao.showUserByEmail(email);
		
		HttpSession session;
		
		if(userList != null) {
			User user = null;
			for(User users : userList) {
				if(email.equals(users.getUserEmail())) {
					user = users;
					break;
				}
			}
			if(email.equals(user.getUserEmail()) && password.equals(user.getUserPassword())) {
				session = request.getSession();
				session.setAttribute("user", user);
				session.setMaxInactiveInterval(600);
				response.sendRedirect("home.jsp");
			}
			else {
				session = request.getSession();
				session.setAttribute("login-unsuccess", "email or password incorrect...");
				response.sendRedirect("login.jsp");
			}
		}else {
			session = request.getSession();
			session.setAttribute("email-null", "please check your email");
			response.sendRedirect("login.jsp");
		}
	}

}
