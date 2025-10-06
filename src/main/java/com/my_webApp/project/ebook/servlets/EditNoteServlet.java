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
 * Servlet implementation class EditNoteServlet
 */
@WebServlet("/EditNoteServlet")
public class EditNoteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		try {
			Integer noteId = Integer.valueOf(request.getParameter("noteId"));
			String content = request.getParameter("post_content");
			String title = request.getParameter("post_title");
			
			PostDao dao = new PostDao();
			boolean status = dao.updateNode(noteId, title, content);
			HttpSession session;
			if(status) {
				System.out.println("update successfully");
				session = request.getSession();
				session.setAttribute("update-msg", "Notes updated successfully...");
				response.sendRedirect("showNotes.jsp");
			}else {
				System.out.println("update not");
				session = request.getSession();
				session.setAttribute("notUpdate-msg", "Notes not updated...");
				response.sendRedirect("showNotes.jsp");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
