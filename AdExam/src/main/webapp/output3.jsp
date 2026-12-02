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
String sid=(String)request.getAttribute("sid");
String sname=(String)request.getAttribute("sname");
String grade=(String)request.getAttribute("grade");
double s1=(double)request.getAttribute("s1");
double s2=(double)request.getAttribute("s2");
double s3=(double)request.getAttribute("s3");
double totalmarks=(double)request.getAttribute("totalmarks");
double avg=(double)request.getAttribute("avg");

%>
<h1>StudentId:<%=sid %></h1>
<h1>Student name:<%=sname %></h1>
<h1>Subject 1 marks:<%=s1 %></h1>
<h1>Subject 2 marks:<%=s2 %></h1>
<h1>Subject 3 marks:<%=s3 %></h1>
<h1>Total Marks:<%=totalmarks %></h1>
<h1>Avreage marks:<%=avg %></h1>
<h1>Grade:<%=grade %></h1>
</body>
</html>