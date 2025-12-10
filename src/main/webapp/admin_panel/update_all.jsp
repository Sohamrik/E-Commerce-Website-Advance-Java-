<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import = "java.sql.*" %>
    <%@page import= "Admin_model.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
	int id = Integer.parseInt(request.getParameter("id"));
	
	admin_pojo_product idd= admin_model.getId(id);
	%>
	<form action = "../update_value" method = "post" >
	Product Id : <input type = "number" name="p_id" value = <%=idd.getS3() %> readonly>
	<br><br>
	Product Name : <input type = "text" name="p_name" value = <%=idd.getS1() %>>
	<br><br>
	Product Description : <input type = "text" name="p_desp" value = <%=idd.getS2() %>>
	<br><br>
	Product Price : <input type = "number" name="p_price" value = <%=idd.getS4() %>>
	<br><br>
	
	<button type = "submit">Update</button>
	</form>
</body>
</html>