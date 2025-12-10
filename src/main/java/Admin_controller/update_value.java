package Admin_controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Admin_model.admin_model;

/**
 * Servlet implementation class update
 */
@WebServlet("/update_value")
public class update_value extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update_value() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int pro_id= Integer.parseInt(request.getParameter("p_id"));
		String pro_name= request.getParameter("p_name");
		String pro_desp= request.getParameter("p_desp");
		int pro_price= Integer.parseInt(request.getParameter("p_price"));
		
		boolean b = admin_model.Update(pro_id,pro_name,pro_desp,pro_price);
		
		if(b)
		{
			response.sendRedirect("admin_panel/index.jsp");
		}
		else
		{
			response.sendRedirect("admin_panel/update_all");
		}
		
	}

}
