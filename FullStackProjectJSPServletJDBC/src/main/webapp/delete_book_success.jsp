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
String msg=(String)request.getAttribute("msg");
String name=(String)session.getAttribute("name");
%>
<h3 style="color:green;">Session belongs to<%=name %></h3>
<h2 style="color:green;"><%=msg %></h2>
</body>
</html>