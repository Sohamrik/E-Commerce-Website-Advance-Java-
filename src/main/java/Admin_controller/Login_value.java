package Admin_controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Admin_model.admin_model;
import Admin_model.admin_pojo;
import Admin_model.admin_pojo_product;

/**
 * Servlet implementation class Login_value
 */
@WebServlet("/Login_value")
public class Login_value extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login_value() {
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
		
		String a = request.getParameter("na");
		String b = request.getParameter("pass");
		
		pw.print(a);
		pw.print("<br>");
		pw.print(b);
		
		
		admin_pojo ap = new admin_pojo(a,b);
		boolean b1 = admin_model.Fetch(ap);
		
		if(b1)
		{
			response.sendRedirect("admin_panel/index.jsp");
		}
		else
		{
			pw.print("not done");
		}
		
	}

}
