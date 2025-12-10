<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="Client_model.*" %>
    <%@page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html lang="en">

  <head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <meta name="description" content="">
    <meta name="author" content="">
    <link href="https://fonts.googleapis.com/css?family=Poppins:100,200,300,400,500,600,700,800,900&display=swap" rel="stylesheet">

    <title>Hexashop Ecommerce HTML CSS Template</title>


    <!-- Additional CSS Files -->
    <link rel="stylesheet" type="text/css" href="all_bootstrap/assets/css/bootstrap.min.css">

    <link rel="stylesheet" type="text/css" href="all_bootstrap/assets/css/font-awesome.css">

    <link rel="stylesheet" href="all_bootstrap/assets/css/templatemo-hexashop.css">

    <link rel="stylesheet" href="all_bootstrap/assets/css/owl-carousel.css">

    <link rel="stylesheet" href="all_bootstrap/assets/css/lightbox.css">
<!--

TemplateMo 571 Hexashop

https://templatemo.com/tm-571-hexashop

-->
    </head>
    
    <body>
    
    <!-- ***** Preloader Start ***** -->
    <div id="preloader">
        <div class="jumper">
            <div></div>
            <div></div>
            <div></div>
        </div>
    </div>  
    <!-- ***** Preloader End ***** -->
    
    
    <!-- ***** Header Area Start ***** -->
    <header class="header-area header-sticky">
        <div class="container">
            <div class="row">
                <div class="col-12">
                    <nav class="main-nav">
                        <!-- ***** Logo Start ***** -->
                        <a href="index.html" class="logo">
                            <img src="all_bootstrap/assets/images/logo.png">
                        </a>
                        <!-- ***** Logo End ***** -->
                        <!-- ***** Menu Start ***** -->
                        <ul class="nav">
                            <li class="scroll-to-section"><a href="index.jsp" class="active">Home</a></li>
                            <li class="scroll-to-section"><a href="#men">Men's</a></li>
                            <li class="scroll-to-section"><a href="#women">Women's</a></li>
                            <li class="scroll-to-section"><a href="#kids">Kid's</a></li>
                            <li class="submenu">
                                <a href="javascript:;">Pages</a>
                                <ul>
                                    <li><a href="about.jsp">About Us</a></li>
                                    <li><a href="product.jsp">Products</a></li>
                                    <li><a href="cart.jsp">Cart(
                                    <%
                                    ArrayList<cart_pojo> all= new ArrayList<cart_pojo>();
                                	all= (ArrayList<cart_pojo>) session.getAttribute("cart_record");
                                    	if(all!=null)
                                    	{
                                    		out.print(all.size());
                                    	}
                                    	else
                                    	{
                                    		out.print(0);
                                    	}
                                    %>
                                    
                                    
                                    )</a></li>
                                    <%
                                    	String ob = (String) session.getAttribute("logInfo");
                                   
                                    	if(ob != null)
                                    	{
                                    %>
                                    <li><a href = "client_logout">Log Out</a>
                                    </li>
                                    <%
                                    	}
                                    	else
                                    	{
                                    %>
                                    
                                    <li><a href="signup.jsp">Sign Up</a></li>
                                    <li><a href="login.jsp">Log In</a></li>
                                    <%
                                    	}
                                    %>
                                    <li><a href="contact.jsp">Contact Us</a></li>
                                </ul>
                            </li>
                            <li class="submenu">
                                <a href="javascript:;">Features</a>
                                <ul>
                                    <li><a href="#">Features Page 1</a></li>
                                    <li><a href="#">Features Page 2</a></li>
                                    <li><a href="#">Features Page 3</a></li>
                                    <li><a rel="nofollow" href="https://templatemo.com/page/4" target="_blank">Template Page 4</a></li>
                                </ul>
                            </li>
                            <li class="scroll-to-section"><a href="#explore">Explore</a></li>
                        </ul>        
                        <a class='menu-trigger'>
                            <span>Menu</span>
                        </a>
                        <!-- ***** Menu End ***** -->
                    </nav>
                </div>
            </div>
        </div>
    </header>
    <!-- ***** Header Area End ***** -->
