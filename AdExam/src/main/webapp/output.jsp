<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String sid=(String)request.getAttribute("sid");
String course=(String)request.getAttribute("course");
String marks=(String)request.getAttribute("marks");
%>
<h1>StudentId:<%=sid %></h1>
<h1>course:<%=course %></h1>
<h1>marks:<%=marks %></h1>
</body>
</html>