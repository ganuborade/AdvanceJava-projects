<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Details</title>
</head>
<body>
    <% 
        String sid = (String)request.getAttribute("sid"); 
        String sname = (String)request.getAttribute("sname"); 
    %>
    <h1>Student details</h1>
    <!-- Fixed typo: background-color -->
    <h3 style="background-color: red;">Student ID: <%= sid %></h3>
    <h3>Student Name: <%= sname %></h3>
</body>
</html>
