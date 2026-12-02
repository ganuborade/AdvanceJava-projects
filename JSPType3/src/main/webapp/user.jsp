<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Check Login</title>
</head>
<body>
<%
String userName = request.getParameter("uname");
String password = request.getParameter("pwd");
if(userName.equals("rohit")&&password.equals("123"))
{	
%>
<jsp:forward page="login_success.jsp">
<jsp:param value="<%=userName %>" name="userName"/>
<jsp:param value="Login Successful<br> Welcome:" name="message"/>
</jsp:forward>
<%
}
else
{
%>

<jsp:forward page="error.jsp">
<jsp:param value="Invalid user name or passward" name="message"/>
</jsp:forward>
<%
}
%>
</body>
</html>