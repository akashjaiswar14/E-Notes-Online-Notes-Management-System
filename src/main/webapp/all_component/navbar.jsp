
<%@page import="com.my_webApp.project.ebook.dto.User"%>
<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setHeader("Expires", "0");
%>
<nav class="navbar navbar-expand-lg navbar-dark bg-custom navbar-custom">
	<a class="navbar-brand" href="index.jsp">Notezz</a>
	<!-- brand stays left -->
	<button class="navbar-toggler" type="button" data-toggle="collapse"
		data-target="#navbarSupportedContent">
		<span class="navbar-toggler-icon"></span>
	</button>

	<div class="collapse navbar-collapse" id="navbarSupportedContent">
		<ul class="navbar-nav mx-auto">
			<!-- center links -->
			<li class="nav-item active"><a class="nav-link" href="home.jsp">Home</a>
			</li>
			<li class="nav-item"><a class="nav-link" href="addNotes.jsp">Add Notes</a>
			</li>
			<li class="nav-item"><a class="nav-link" href="showNotes.jsp">Show Notes</a>
			</li>
		</ul>

		<%
		User user = (User) session.getAttribute("user");
		if (user != null) {
		%>
		<div>
			<a href="login.jsp" class="btn btn-light mr-2" data-toggle="modal"
				data-target="#exampleModal" type="submit"><i class="fa fa-user"
				aria-hidden="true"></i> <%=user.getUserName()%></a> 
				
			<a href="LogoutServlet" class="btn btn-light" type="submit" method="post"><i
				class="fa fa-sign-out" aria-hidden="true"></i> Logout</a>
		</div>
		
		<!-- Modal -->
		<div class="modal fade" id="exampleModal" tabindex="-1" role="dialog"
			aria-labelledby="exampleModalLabel" aria-hidden="true">
			<div class="modal-dialog" role="document">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title" id="exampleModalLabel">Profile</h5>
						<button type="button" class="close" data-dismiss="modal"
							aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<div class="modal-body">
						<div class="container text-center">
							<i class="fa fa-user fa-3x" aria-hidden="true"></i>
							<h5></h5> 
							<table class="table">
								<tbody>
									<tr>
										<th>User name</th>
										<td><%=user.getUserName() %></td>
									</tr>
									<tr>
										<th>User email</th>
										<td><%=user.getUserEmail() %></td>
									</tr>
								</tbody>
							
							</table>
							<div>
								<button type="button" class="btn btn-secondary"
								data-dismiss="modal">Close</button>
							</div>
						
						</div>
					</div>
				</div>
			</div>
		</div>

		<%
		} else {
		%>
		<div class="form-inline">
			<a href="login.jsp" class="btn btn-light mr-2">Login</a>
			<a href="register.jsp" class="btn btn-light">Register</a>
		</div>
		<%
		}
		%>

	</div>

	
</nav>
