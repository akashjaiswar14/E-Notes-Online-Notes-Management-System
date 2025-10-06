<%@page import="com.my_webApp.project.ebook.dto.Post"%>
<%@page import="com.my_webApp.project.ebook.dao.PostDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Notes</title>
<%@include file="all_component/allCss.jsp"%>
</head>
<body>
	<%
	User us = (User) session.getAttribute("user");
	if (us == null) {
		response.sendRedirect("login.jsp");
		session.setAttribute("withoutLogin", "Please login...");
	}
	%>

	<%
	Integer noteId = Integer.valueOf(request.getParameter("note_id"));
	PostDao dao = new PostDao();
	Post post = dao.getPostById(noteId);
	%>
	<div class="container-fluid">
		<%@include file="all_component/navbar.jsp"%>
		<h1 class="text-center">Edit Your Notes</h1>
		<div class="container">
			<div class="row">
				<div class="col-md-12">
					<form action="EditNoteServlet" method="post">
						<input type="hidden" value="<%=noteId%>" name="noteId">

						<div class="form-group">

							<label for="exampleInputEmail1">Enter Title</label> <input
								type="text" class="form-control" id="exampleInputEmail1"
								aria-describedby="emailHelp" name="post_title" value="<%=post.getTitle() %>"
								required="required">
						</div>
						<div class="form-group">
							<label for="exampleInputEmail1">Notes Content</label>
							<textarea rows="9" cols="" class="form-control"
    						name="post_content" required="required"><%=post.getContent() %></textarea>
						</div>
						<div class="container text-center">
							<button type="submit" class="btn btn-primary">Save Notes</button>
						</div>
					</form>
				</div>

			</div>

		</div>
	</div>



	<%@include file="all_component/footer.jsp"%>
</body>
</html>