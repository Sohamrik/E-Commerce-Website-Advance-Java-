<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<jsp:include page="top.jsp"/>
<!-- ***** Main Banner Area Start ***** -->
    <div class="page-heading" id="top">
        <div class="container">
            <div class="row">
                <div class="col-lg-12">
                    <div class="inner-content">
                        <h2>Please Pay Now</h2>
                        
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ***** Main Banner Area End ***** -->
   <%
    double total = ((Double)session.getAttribute("grandTotal"));
    total *= 100;
    String s = (String)session.getAttribute("logInfo");
   %>
    <center><button id="rzp-button1" class="btn btn-success">Pay</button></center>
	
	<script src="https://checkout.razorpay.com/v1/checkout.js"></script>
	<script>
		var options = {
    		"key": "rzp_test_BZagLDbQEnoikk", //Enter the Key ID generated from the Dashboard
    		"amount": "<%=total %>", //Amount is in currency subunits. Default currency is INR. Hence, 50000 refers to 50000 paise
    		"currency": "INR",
    		"name": "<%=s %>",
    		"description": "Test Transaction",
    		"image": "https://example.com/your_logo",
   			// "order_id": "order_9A33XWu170gUtm", //This is a sample Order ID. Pass the id obtained in the response of Step 1
    		"handler": function (response){
    		console.log(response);
      		/* alert(response.razorpay_payment_id);
        	alert(response.razorpay_order_id);
        	alert(response.razorpay_signature)*/
    		},
    		"prefill": {
        		"name": "Hati Kumar",
        		"email": "gaurav.kumar@example.com",
        		"contact": "9999999999"
    		},
    		"notes": {
        		"address": "Razorpay Corporate Office"
    		},
    		"theme": {
        		"color": "#3399cc"
    	}
	};
	var rzp1 = new Razorpay(options);
	rzp1.on('payment.failed', function (response){
        alert(response.error.code);
        alert(response.error.description);
        alert(response.error.source);
        alert(response.error.step);
        alert(response.error.reason);
        alert(response.error.metadata.order_id);
        alert(response.error.metadata.payment_id);
	});
	document.getElementById('rzp-button1').onclick = function(e){
    	rzp1.open();
    	e.preventDefault();
	}
	</script>
<br>
    
    <jsp:include page="bottom.jsp"/>