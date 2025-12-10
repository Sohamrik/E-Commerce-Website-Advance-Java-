<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="Admin_model.*" %>
    <%@page import="java.util.ArrayList" %>
    <%
    	int i = Integer.parseInt(request.getParameter("id"));
    	admin_pojo_product idd = admin_model.getId(i);
    %>
<!DOCTYPE html>
<jsp:include page="top.jsp"/>
	<!-- ***** Main Banner Area Start ***** -->
    <div class="page-heading" id="top">
        <div class="container">
            <div class="row">
                <div class="col-lg-12">
                    <div class="inner-content">
                        <h2>Single-product</h2>
                        <span>Awesome &amp; Creative HTML CSS layout by TemplateMo</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ***** Main Banner Area End ***** -->
    
    
    <!-- ***** Product Area Starts ***** -->
    <section class="section" id="product">
        <div class="container">
            <div class="row">
                <div class="col-lg-8">
                <div class="left-images">
                    <img src="<%=idd.getS5() %>" alt="">
                    <!-- <img src="assets/images/single-product-02.jpg" alt="">  -->
                </div>
            </div>
            <div class="col-lg-4">
                <div class="right-content">
                <form action="show_details" method="post">
                    <h4><%=idd.getS1() %></h4>
                    <span class="price"><i class="fa fa-inr" aria-hidden="true"></i><%=idd.getS4() %></span>
                    <ul class="stars">
                        <li><i class="fa fa-star"></i></li>
                        <li><i class="fa fa-star"></i></li>
                        <li><i class="fa fa-star"></i></li>
                        <li><i class="fa fa-star"></i></li>
                        <li><i class="fa fa-star"></i></li>
                    </ul>
                    <span>Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod kon tempor incididunt ut labore.</span>
                    <div class="quote">
                        <i class="fa fa-quote-left"></i><p>Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiuski smod.</p>
                    </div>
                    <div class="quantity-content">
                        <div class="left-content">
                            <h6>No. of Orders</h6>
                        </div>
                        <div class="right-content">
                            <div class="quantity buttons_added">
                                <input type="button" value="-" class="minus"><input type="number" step="1" min="1" max="" name="quantity" value="1" title="Qty" class="input-text qty text" size="4" pattern="" inputmode=""><input type="button" value="+" class="plus">
                            </div>
                        </div>
                        
                    </div>
                    <input type="hidden" name="id" value="<%=idd.getS3() %>">
                    <div class="quantity-content">
                    	<button type="submit" name="bt" class="btn btn-secondary" value="cart">Add To Cart</button> 
                    	<button type="submit" name="bt" class="btn btn-secondary" value="buy" style="margin-left: 50px;">Buy Now</button>
                    </div>
                    <div class="total">
                        <div class="main-border-button"> </div>
                    </div>
                    </form>
                </div>
            </div>
            </div>
        </div>
    </section>
    <!-- ***** Product Area Ends ***** -->
    
    
    <jsp:include page="bottom.jsp"/>
</body>
</html>