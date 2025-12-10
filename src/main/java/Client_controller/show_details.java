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

import Admin_model.admin_model;
import Admin_model.admin_pojo_product;
import Client_model.cart_pojo;

/**
 * Servlet implementation class show_details
 */
@WebServlet("/show_details")
public class show_details extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public show_details() {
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
		
		int id;
		String qntity;
		
		id =Integer.parseInt(request.getParameter("id"));
		qntity = request.getParameter("quantity");
		admin_pojo_product ap= admin_model.getId(id);
		HttpSession sess = request.getSession();
		cart_pojo cp = new cart_pojo(ap.getS5(),ap.getS1(),id,qntity,ap.getS4());
		
		if(sess.getAttribute("cart_record")==null) {
			ArrayList <cart_pojo> cart=new ArrayList();
			cart.add(cp);
			sess.setAttribute("cart_record",cart);
		}
		else 
		{
			ArrayList<cart_pojo> all = (ArrayList<cart_pojo>)sess.getAttribute("cart_record");
			int f=0;
			for(cart_pojo cpp:all) 
			{
				if(cpp.getA2()==id)
				{
					int qt=Integer.parseInt(cpp.getA3())+ Integer.parseInt(qntity);
					cpp.setA3(""+qt);
					f=1;
				}
			}
			if(f==0)
			{
				all.add(cp);
			}
			sess.setAttribute("cart_record",all);
				
		}
		response.sendRedirect("cart.jsp");
	
	}

}
