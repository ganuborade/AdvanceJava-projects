<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String pid=(String)request.getAttribute("pid");
String pname=(String)request.getAttribute("pname");
double price=(double)request.getAttribute("price");
int qnt=(int)request.getAttribute("qnt");
double total=(double)request.getAttribute("total");
if(total>5000)
{
%>
<c:out value="Eligibal for discount"/>
<%}
else{
%>
<c:out value=" Not Eligibal for discount"/>
<%} %>

<h2>Product Info</h2>
PID:<c:out value="${pid}"></c:out><br>
PName:<c:out value="${pname}"></c:out><br>
Price:<c:out value="${price}"></c:out><br>
Quantity:<c:out value="${qnt}"></c:out><br>
Total:<c:out value="${total}"></c:out><br>
</body>
</html>