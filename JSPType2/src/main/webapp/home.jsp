<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
List<String> list=new ArrayList<>(); %>

<%@ include file="header.jsp" %>
<div class="content">
	<h2>Product list</h2>
	<ul>
		<li>Laptop-50,000</li>
		<li>Tv-35,000</li>
		<li>Mobile-89,900</li>
	</ul>
	
</div>
<%@ include file="footer.jsp" %>
</body>
</html>