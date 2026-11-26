<!DOCTYPE html>
<html>
<head>
    <title>JSP Demo - Input</title>
</head>
<body>

	<!-- Header -->
	<%@include file="components/header.jsp" %>

	<!-- Scriplet Tags Demo -->
    <h3>Enter Your Name</h3>
    <form action="servlet1" method="post">
        Name: <input type="text" name="username" required />
        <input type="submit" value="Submit" />
    </form>
    
    <hr>
    
    <!-- Error Page Demo -->
    <a href="exception_page.jsp">JSP Error Page Demo</a>
    
    <!-- Footer -->
    	<%@include file="components/footer.jsp" %>
</body>
</html>