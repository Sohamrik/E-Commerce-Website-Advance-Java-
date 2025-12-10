<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="Client_model.*" %>
    <%@page import="java.util.ArrayList" %>
<!DOCTYPE html>
<jsp:include page="top.jsp"/>
<!-- ***** Main Banner Area Start ***** -->
    <div class="page-heading" id="top">
        <div class="container">
            <div class="row">
                <div class="col-lg-12">
                    <div class="inner-content">
                        <h2>Check Your Cart</h2>
                        <span>Awesome &amp; Creative HTML CSS layout by TemplateMo</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ***** Main Banner Area End ***** -->
<%
	ArrayList<cart_pojo> all= new ArrayList<cart_pojo>();
	all= (ArrayList<cart_pojo>) session.getAttribute("cart_record");
	double gtp=0;
	if(all==null)
	{
%>	

	
	<div>
		<div>
			<h1>Cart Empty</h1>
		</div>
	</div>
	
	<%
	}
	else
	{
	%>
	<div class="jumbotron">
		<table class="table table_bordered">
			<tr>
			<th>Image</th>
			<th>Name</th>
			<th>Id</th>
			<th>Quantity</th>
			<th>Price</th>
			<th>Action</th>
			</tr>
			<%
				int i=0;
				for(cart_pojo cp: all)
				{
			%>
				<tr>
				<td><img src="<%=cp.getA5() %>" height="100" width="100"></td>
				<td><%=cp.getA1() %></td>
				<td><%=cp.getA2() %></td>
				<td><%=cp.getA3() %></td>
				<td><%=cp.getA4() %></td>
			<%
				gtp=gtp+cp.getTotalPrice();
				session.setAttribute("grandTotal",gtp);
	 
			%>
				<td><a href="remove_cart?index=<%=i++%>" class="btn btn-danger">Remove</a></td>
				</tr>
			<%
				}
			 %>
		</table>
	
	
	<div class="row">
		<div class="col-lg-4"></div>
		<div class="col-lg-4">
			<div class="" >
				<center>
					<div>
						<h1> Total Rs. <%= gtp %></h1>
						<a href ="checkout" class="btn btn-info">Proceed</a>
					</div>
				</center>
			</div>
		</div>
		<div class="col-lg-4"></div>
	</div>
</div>
<%
	}
	%>
<jsp:include page="bottom.jsp"/>
