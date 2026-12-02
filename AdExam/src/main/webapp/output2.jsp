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
String pcode=(String)request.getAttribute("pcode");
String pname=(String)request.getAttribute("pname");
double price=(double)request.getAttribute("price");
int qty=(int)request.getAttribute("qty");
double dis=(double)request.getAttribute("dis");
double total=(double)request.getAttribute("total");
double disAmt=(double)request.getAttribute("disAmt");
double finalBill=(double)request.getAttribute("finalBill");
%>
<h1>Product Code:<%=pcode %></h1>
<h1>Product name:<%=pname %></h1>
<h1>Price:<%=price %></h1>
<h1>Quantity:<%=qty %></h1>
<h1>Disscount percentage:<%=dis %></h1>
<h1>Total amount:<%=total %></h1>
<h1>Disscount Amount:<%=disAmt %></h1>
<h1>Final Bill Amount:<%=finalBill %></h1>
</body>
</html>