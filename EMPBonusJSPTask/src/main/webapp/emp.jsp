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
String eid=(String)request.getAttribute("eid");
String ename=(String)request.getAttribute("ename");
double bsal=(double)request.getAttribute("bsal");
int yoe=(int)request.getAttribute("yoe");

%>
<%!public double calBonus(double bsal,int yoe)
{
	
	double bonus=0;
	if(yoe<2)
	{
		bonus=bsal*0.5;
	}
	else if(yoe>=2&&yoe<=5)
	{
		bonus=bsal*0.10;
	}
	else if(yoe>=6&&yoe<=10)
	{
		bonus=bsal*0.15;
	}
	else
	{
		bonus=bsal*0.20;
	}
	
	return bonus;
}
%>
<%double totalSal=bsal+calBonus(bsal,yoe); %>
<h1 style="color:red;align:center;">Employee details</h1>
<h2>EmpID:<%=eid %></h2>
<h2>EmpName:<%=ename %></h2>
<h2>BasicSal:<%=bsal %></h2>
<h2>YOE:<%=yoe %></h2>
<h2>TotalSal:<%=totalSal %></h2>
</body>
</html>