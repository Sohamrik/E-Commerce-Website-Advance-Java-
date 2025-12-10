<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<form action = "../insert_value" method = "post" enctype = "multipart/form-data">
	Product Id : <input type = "number" name="p_id">
	<br><br>
	Product Name : <input type = "text" name="p_name">
	<br><br>
	Product Description : <input type = "text" name="p_desp">
	<br><br>
	Product Price : <input type = "number" name="p_price">
	<br><br>
	Product Image : <input type = "file" name="p_img">
	<br><br>
	<button type = "submit">Insert</button>
	</form>

</body>
</html>