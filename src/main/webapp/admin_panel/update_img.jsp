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
	<form action="../update_img_value" method ="post" enctype= "multipart/form-data">
		Product Id: <input type= "number" name="p_id" value="<%= idd.getS3() %>" readonly>
		<br><br>
		Product Image: <img src ="../<%=idd.getS5()%>" height="100px" width="100px">
		<input type = "file" name="fi">
		<br><br>
		<button type="submit">Update</button>
	</form>
	
</body>
</html>