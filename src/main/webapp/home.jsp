<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Home</title>
	<%@include file="all_component/allCss.jsp" %>
</head>
<body>
	
	<%
	response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
	response.setHeader("Pragma", "no-cache");
	response.setHeader("Expires", "0");
	%>

	<%User us = (User)session.getAttribute("user");
		if(us == null){
			response.sendRedirect("login.jsp");
			session.setAttribute("withoutLogin","Please login...");
		}
	%>
	<%if(us != null){ %>
			<input type="hidden" value="<%=us.getId() %>" name="id">
	<%} %>
	
	<div class="container-fluid p-0" >
		<%@include file="all_component/navbar.jsp" %>
		<div class="card py-5">
			<div class="card-body text-center">
				<img alt="" src="image/notes_pic.jpg" class="img-fluid mx-auto" style="max-width: 300px">
				<h1>Start taking your notes</h1>
				<a href="addNotes.jsp" class="btn btn-outline-primary">Start here</a>
			</div>
		
		</div>
	
	</div>
	<%@include file="all_component/footer.jsp" %>
</body>
</html>