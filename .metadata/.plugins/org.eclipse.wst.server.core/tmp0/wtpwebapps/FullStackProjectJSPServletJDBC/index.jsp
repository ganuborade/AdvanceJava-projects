<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.bean.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
AdminBean ab=(AdminBean)request.getAttribute("abean");
String msg=(String)request.getAttribute("msg");
%>
<h1 style="color:green;"><%=msg %></h1>
<h2><a href="book_info.html">Add Book Details</a></h2>
<h2><a href="view_book.html">View Book Details By Code</a></h2>
<h2><a href="viewAllBooks">View All Book Details</a></h2>
<h2><a href="update.html">Update Book </a></h2>
<h2><a href="delete.html">Delete Book</a></h2>
<h2><a href="logout">LogOut </a></h2>
</body>
</html>