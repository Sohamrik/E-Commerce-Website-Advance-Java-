<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<jsp:include page="top.jsp"/>
<!-- name,address,email,phn,username,pass -->
 <!-- ***** Main Banner Area Start ***** -->
    <div class="page-heading about-page-heading" id="top">
        <div class="container">
            <div class="row">
                <div class="col-lg-12">
                    <div class="inner-content">
                        <h2>Sign Up</h2>
                        <span>Awesome, clean &amp; creative HTML5 Template</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ***** Main Banner Area End ***** -->
<div class="row">
	<div class="col"></div>
	<div class="col">
		<div class="card" style="width: 500px; background-color: rgb(217, 217, 217); padding:10px;">
			<form action = "form_value" method="post" id="contact">
			<input type = "text" name = "na" placeholder="Enter Your Name" id="name" class="form-control">
			<br><br>
			<textarea rows="5" cols="23" name = "add" placeholder="Enter Your Address" class="form-control"></textarea>
			<br><br>
			<input type = "email" name = "email" placeholder="Enter Your Email Id" id="name" class="form-control">
			<br><br>
			<input type= "number" name = "phn" placeholder="Enter Your Phone Number" id="name" class="form-control">
			<br><br>
			<input type= "text" name = "user" placeholder="Enter Your Username" id="name" class="form-control">
			<br><br>
			<input type= "password" name = "pass" placeholder="Enter Your Password" id="name" class="form-control">
			<br><br>
			<button type = "submit" class="btn btn-info" style="width:200px; margin-left: 140px;">Submit</button>
			</form>
		</div>
	</div>
	<div class="col"></div>
</div>
<jsp:include page="bottom.jsp"/>
