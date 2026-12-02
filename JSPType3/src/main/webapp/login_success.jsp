<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	String userName=request.getParameter("userName");
	String msg=request.getParameter("message");
	
%>

<h1 style="color:green; align:center;"><%=msg %><%=userName %></h1>
</body>
</html>