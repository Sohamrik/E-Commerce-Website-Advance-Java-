package Client_controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Client_model.client_model;
import Client_model.sign_up_pojo;

/**
 * Servlet implementation class login_value
 */
@WebServlet("/login_value")
public class login_value extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public login_value() {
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
	
		String username = (request.getParameter("user"));
		String password = (request.getParameter("pass"));
		
		boolean b = client_model.Fetch(username,password);
		HttpSession ses = request.getSession();
		
		if(b)
		{
			ses.setAttribute("logInfo", username);
			response.sendRedirect("index.jsp");
		}
		else
		{
			response.sendRedirect("login.jsp");
		}
	}

}
