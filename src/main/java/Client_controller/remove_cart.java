package Client_controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Client_model.cart_pojo;

/**
 * Servlet implementation class remove_cart
 */
@WebServlet("/remove_cart")
public class remove_cart extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public remove_cart() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		int rid=Integer.parseInt(request.getParameter("index"));
		HttpSession session= request.getSession();
		ArrayList<cart_pojo> all= new ArrayList<cart_pojo>();
		all= (ArrayList<cart_pojo>) session.getAttribute("cart_record");
		if(all.size()==1)
		{
			all=null;
		}
		else
		{
			all.remove(rid);
		}
		session.setAttribute("cart_record", all);
		response.sendRedirect("cart.jsp");
	}

}
