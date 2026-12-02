<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="student" class="com.nit.Student">
</jsp:useBean>

<jsp:setProperty property="sname" name="student" value="Rohit"/>
<jsp:setProperty property="course" name="student" value="Java Full Stack"/>
<label>Student Name:</label>
<jsp:getProperty property="sname" name="student"/><br>

<label>Student Course:</label>
<jsp:getProperty property="course" name="student"/>
</body>
</html>