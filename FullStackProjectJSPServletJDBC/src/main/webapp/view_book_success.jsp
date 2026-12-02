<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.bean.BookBean"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
BookBean bean=(BookBean) request.getAttribute("bean");
String msg=(String)request.getAttribute("msg");
String adminName=(String)request.getAttribute("adminName");
%>
<h1>Page belongs to:<%=adminName %></h1>

<h4 style="color:green;"><%=msg %></h4>
<h2>Book Details</h2>

<h3>BookName:<%=bean.getBcode() %></h3>
<h3>BookName:<%=bean.getBname() %></h3>
<h3>Author:<%=bean.getAuthor() %></h3>
<h3>Price:<%=bean.getPrice() %></h3>
<h3>Quantity:<%=bean.getQty() %></h3>

<h2><a href="view_book.html">Back</a></h2>
</body>
</html>