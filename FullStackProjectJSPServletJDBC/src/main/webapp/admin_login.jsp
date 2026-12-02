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

if(msg!=null)
{
	
%>
<h1><%=msg %></h1>
<%}
else
{
%>
<h1></h1>
<%}
%>
<form action="login" method="post">

Admin Name: <input type="text" name="name"><br>
Password: <input type="password" name="pwd"><br>

<input type="submit" value="LOGIN">
</form>
</body>
</html>