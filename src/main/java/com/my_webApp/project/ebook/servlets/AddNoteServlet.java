package com.my_webApp.project.ebook.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.my_webApp.project.ebook.dao.PostDao;

@WebServlet("/AddNoteServlet")
public class AddNoteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddNoteServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int uId = Integer.parseInt(request.getParameter("id"));
		String title = request.getParameter("post_title");
		String content = request.getParameter("post_content");
		
		
		PostDao dao = new PostDao();
		HttpSession session;
		boolean status = dao.addNotes(title, content, uId);
		
		if(status) {
			System.out.println("data inserted");
			session = request.getSession();
			session.setAttribute("post-added", "post added successfully...");
			response.sendRedirect("showNotes.jsp");
		}
		else {
			System.out.println("not inserted");
			session = request.getSession();
			session.setAttribute("post-not-added", "post not added...");
			response.sendRedirect("showNotes.jsp");
		}
		
		
	}

}
