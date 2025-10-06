<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Register page</title>
	<%@include file="all_component/allCss.jsp" %>
	<style>
		body{
			 overflow-y: auto;
		}
		/* Full page background gradient and center */
		.form-page {
			flex: 1;
		    display: flex;
		    justify-content: center;
		    align-items: center;
		    min-height: calc(100vh - 60px); /* full screen minus navbar */
		    background: linear-gradient(
		        90deg, 
		        rgba(173, 20, 87, 1) 0%, 
		        rgba(245, 0, 87, 1) 50%, 
		        rgba(255, 128, 171, 1) 100%
		    );
		}
		
		/* Form container styling */
		.center-form {
		    background: rgba(255, 255, 255, 0.1); /* semi-transparent */
		    padding: 30px;
		    border-radius: 15px;
		    width: 100%;
		    max-width: 400px;
		    box-shadow: 0 8px 20px rgba(0, 0, 0, 0.3);
		    display: flex;
		    flex-direction: column;
		    margin-bottom: 30px;
		}
		
		/* Form title */
		.center-form h2 {
		    color: white;
		    text-align: center;
		    margin-bottom: 20px;
		}
		
		/* Input fields */
		.center-form input {
		    padding: 12px 15px;
		    margin: 10px 0;
		    border: none;
		    border-radius: 25px;
		    outline: none;
		}
		
		/* Button */
		.center-form button {
		    padding: 12px;
		    margin-top: 15px;
		    border: none;
		    border-radius: 25px;
		    background-color: #fff;
		    color: #AD1457;
		    font-weight: bold;
		    cursor: pointer;
		    transition: 0.3s;
		}
		
		.center-form button:hover {
		    background-color: #f50057;
		    color: white;
		}
		.form-icon {
		    text-align: center;
		    font-size: 50px;          /* icon size */
		    color: #fff;              /* icon color */
		    margin-bottom: 15px;      /* space below icon */
		}
		.login-link {
		    color: #ad1457;           /* same as navbar */
		    font-weight: bold;
		    text-decoration: none;
		}
		
		.login-link:hover {
		    color: black;           /* optional hover effect */
		    text-decoration: underline;
		}
		

		
	</style>
</head>
<body>
	<%@include file="all_component/navbar.jsp" %>
	<div class="form-page">
    <form class="center-form" action="InsertUserDetails" method = "post">
    	<div class="form-icon">
        	<i class="fa fa-user-plus" aria-hidden="true"></i>
    	</div>
        <h2>Registration</h2>
        
        
        <%String reRegMsg = (String)session.getAttribute("alreadyExist");
		if(reRegMsg != null){%>
			<div class="alert alert-danger" role="alert"><%=reRegMsg %></div>
		<%session.removeAttribute("alreadyExist");
		}%>
        
		<%String regMsg = (String)session.getAttribute("reg-success");
		if(regMsg != null){%>
			<div class="alert alert-success" role="alert"><%=regMsg%>for login<a href = "login.jsp">click here</a></div>
		<%session.removeAttribute("reg-success");
		}%>
		
		<%String failMsg = (String)session.getAttribute("reg-unSuccess");
		if(failMsg != null){%>
			<div class="alert alert-danger" role="alert"><%=failMsg %></div>
		<%session.removeAttribute("reg-unSuccess");
		}%>
		
			
        <input type="text" name="name" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Register</button>
        <p class="text-center mt-2">
        	New user? <a href="login.jsp" class="login-link">Login</a>
    	</p>
    </form>
</div>

	<%@include file="all_component/footer.jsp" %>
	
</body>
</html>