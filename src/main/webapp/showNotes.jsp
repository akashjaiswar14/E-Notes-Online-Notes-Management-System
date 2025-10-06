<%@page import="com.my_webApp.project.ebook.dto.Post"%>
<%@page import="java.util.List"%>
<%@page import="com.my_webApp.project.ebook.dao.PostDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Show Notes</title>
	<%@include file="all_component/allCss.jsp" %>
</head>
<body>
	<%@include file="all_component/navbar.jsp" %>
	
	<%User us = (User)session.getAttribute("user");
		if(us == null){
			response.sendRedirect("login.jsp");
			session.setAttribute("withoutLogin","Please login...");
		}
	%>
	
	<%String updateMsg = (String)session.getAttribute("update-msg");
	 if(updateMsg != null){%>
		 <div class="alert alert-success" role="alert"><%=updateMsg%></div>
	 <% session.removeAttribute("update-msg");
	 }
	  %>
	  
	  <%String delMsg = (String)session.getAttribute("post-deleted");
	 if(delMsg != null){%>
		 <div class="alert alert-success" role="alert"><%=delMsg%></div>
	 <% session.removeAttribute("post-deleted");
	 }%>
	 
	   <%String notDelMsg = (String)session.getAttribute("post-not-deleted");
	 if(notDelMsg != null){%>
		 <div class="alert alert-danger" role="alert"><%=notDelMsg%></div>
	 <% session.removeAttribute("post-not-deleted");
	 }%>
	 
	 <%String noteAdd = (String)session.getAttribute("post-added");
	 if(noteAdd != null){%>
		 <div class="alert alert-success" role="alert"><%=noteAdd%></div>
	 <% session.removeAttribute("post-added");
	 }%>
	 
	 <%String noteNotAdd = (String)session.getAttribute("post-not-added");
	 if(noteNotAdd != null){%>
		 <div class="alert alert-danger" role="alert"><%=noteNotAdd%></div>
	 <% session.removeAttribute("post-not-added");
	 }%>
	 
	
	
	
	
	<div class="container">
		<h2 class="text-center"> All Notes</h2>
		<div class="row">
			<div class="col-md-12">
			<%if(us != null){
					PostDao pd = new PostDao();
					List<Post> post = pd.getAllPost(us.getId());
					if(post != null && !post.isEmpty()){
						for(Post po : post){%>
						<div class="card mt-3">
							<img src="image/notes_pic.jpg" 
						     alt="Note Image" 
						     style="width:150px; height:auto; border-radius:8px; mx-auto"
							style="max-width: 100px;">
							
							<div class="card-body p-4">
							
							
								<h5 class="card-title"><%=po.getTitle() %></h5>
								<p><%=po.getContent() %></p>
								<p>
									<b class="text-success">Published By: <%=us.getUserName() %></b></br>
									<b class="text-primary"></b>
								</p>
								
								<p>
									<b class="text-success " >Published Date: <%=po.getPdate() %></b></br>
									<b class="text-primary"></b>
								</p>
								<div class="container text-center mt-2">
								
									<a href="DeleteServlet?note_id=<%=po.getId() %>" class="btn btn-danger">Delete</a>
									<a href="edit.jsp?note_id=<%=po.getId() %>" class="btn btn-primary">Edit</a>
								</div>
							</div>
						</div>
					<%}
					}else{%>
						<div class="text-center text-danger mt-20">Notes are not Posted yet...Please post a note</div>
					<%}
					
			}						
			%>
				
			
			</div>
		
		</div>
	
	</div>
	
	
	<%@include file="all_component/footer.jsp" %>
</body>
</html>