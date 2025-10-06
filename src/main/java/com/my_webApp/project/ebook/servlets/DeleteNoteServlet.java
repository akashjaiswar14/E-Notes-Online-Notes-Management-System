package com.my_webApp.project.ebook.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.my_webApp.project.ebook.dao.PostDao;

/**
 * Servlet implementation class DeleteServlet
 */
@WebServlet("/DeleteServlet")
public class DeleteNoteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteNoteServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Integer noteId = Integer.valueOf(request.getParameter("note_id"));
		
		PostDao dao = new PostDao();
		
		boolean status = dao.deletePostById(noteId);
		HttpSession session;
		if(status) {
			System.out.println("post deleted successfully...");
			session = request.getSession();
			session.setAttribute("post-deleted", "post deleted successfully...");
			response.sendRedirect("showNotes.jsp");
		}
		else {
			System.out.println("post not deleted successfully...");
			session = request.getSession();
			session.setAttribute("post-not-deleted", "post not deleted successfully...");
			response.sendRedirect("showNotes.jsp");
		}
		
	}


}
