<%@ page language="java" 
	contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" 
	isErrorPage="false" 
	errorPage="error_page.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Exception Page</title>
</head>
<body>

	<%
		int a = 10;
		int b = 0;
	
		// Arithmatic exception
		int c = a / b;
	%>

	<h1> Result is: <%= c %> </h1>

</body>
</html>