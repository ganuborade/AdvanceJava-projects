<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.bean.BookBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
BookBean bean=(BookBean)request.getAttribute("bean");
%>
<form action="edit" method="post">
Price=<input type="number" name="price" value="<%=bean.getPrice()%>"><br>
Quantity=<input type="number" name="qty" value="<%=bean.getQty()%>"><br>
<input type="hidden" name="bcode" value="<%=bean.getBcode()%>"><br>
<input type="submit" value="Update">
</form>
</body>
</html>