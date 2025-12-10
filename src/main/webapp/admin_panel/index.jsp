<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@page import= "java.util.ArrayList" %>
    <%@page import= "Admin_model.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
	

			ArrayList<admin_pojo_product> all = admin_model.getAll();
	%>
		<h1><a href = "insert.jsp">Insert</a></h1>
		<br>
		<table border = "1px">
		<tr>
			<th>Product Id</th>
			<th>Product Name</th>
			<th>Product Description</th>
			<th>Product Price</th>
			<th>Product Image</th>
			<th>Action</th>
			<th>Action</th>
		</tr>
		
		<%
				for(admin_pojo_product rs : all)
				{
		%>
		
		<tr>
			<td><%=rs.getS3() %></td>
			<td><%=rs.getS1() %></td>
			<td><%=rs.getS2() %></td>
			<td><%=rs.getS4() %></td>
			<td><img src ="../<%=rs.getS5()%>" height="100px" width="100px">
			<br>
			<a href ="update_img.jsp?id=<%= rs.getS3()%>">Update Image</a></td>
			<td><a href ="../delete?id=<%= rs.getS3() %>">Delete</a></td>
			<td><a href ="update_all.jsp?id=<%= rs.getS3() %>">Update</a></td>
		</tr>
		<% 
		} 
		%>
		
		</table>
		<h1><a href="../logout">Log out</a></h1>
</body>
</html>  