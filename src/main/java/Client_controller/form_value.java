package Client_controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Client_model.client_model;
import Client_model.sign_up_pojo;


/**
 * Servlet implementation class form_value
 */
@WebServlet("/form_value")
public class form_value extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public form_value() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		String s1 = (request.getParameter("na"));
		String s2 = (request.getParameter("add"));
		String s3 = (request.getParameter("email"));
		long s4 = Long.parseLong(request.getParameter("phn"));
		String s5 = (request.getParameter("user"));
		String s6 = (request.getParameter("pass"));
		
		sign_up_pojo sp = new sign_up_pojo (s1,s2,s3,s4,s5,s6);
		boolean b = client_model.Insert(sp);
		
		if(b)
		{
			response.sendRedirect("index.jsp");
		}
		else
		{
			response.sendRedirect("signup.jsp");
		}
		
	}

}
