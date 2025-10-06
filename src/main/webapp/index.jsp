<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Home Page</title>
	<%@include file="all_component/allCss.jsp" %>
	<style type="text/css">
		body {
		    margin: 0;    
		    padding: 0;
		    background: lightpink; 
		    overflow-x: hidden;
		}
		.back-img{
			position: relative;
			background: lightpink url("image/note_image.png") no-repeat center center;
		    background-size: cover; 
		    width: 100vw;            
		    height: 80vh;  
		    margin-top: 30px;
		}
		.back-img::before {
		    content: "";
		    position: absolute;
		    top: 0; left: 0;
		    width: 100%; height: 100%;
		    background: rgba(255, 182, 193, 0.5); 
		    z-index: 1;
		}
	</style>
</head>
<body>
	<%@include file="all_component/navbar.jsp" %>
	<div class="container-fluid back-img">
		<div class="text-center" >
			<h1 style="color: #ad1457;"><i class="fa fa-book" aria-hidden="true"></i> Save your notes</h1>
			<a href="login.jsp" class="btn btn-light"><i class="fa fa-user" aria-hidden="true"></i> Login</a>
			<a href="register.jsp" class="btn btn-light"><i class="fa fa-user-plus" aria-hidden="true"></i> Register</a>
		</div>
	</div>
	<%@include file="all_component/footer.jsp" %>
</body>
</html>