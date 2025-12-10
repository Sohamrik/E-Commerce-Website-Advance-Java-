package Admin_controller;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import Admin_model.admin_model;
import Admin_model.admin_pojo_product;

/**
 * Servlet implementation class insert_value
 */
@WebServlet("/insert_value")
public class insert_value extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public insert_value() {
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
		
		int pro_id = 0, pro_price = 0;
		String  pro_name = "", pro_desp = "", pro_img = "";
		
		if(ServletFileUpload.isMultipartContent(request))
		{
			try
			{	
				List<FileItem> multipart = new ServletFileUpload(new DiskFileItemFactory()).parseRequest(request);
				System.out.println(multipart);
				pw.print(multipart);
				for(FileItem item:multipart)
				{
					
					if(!item.isFormField())
					{
						File f = new File(item.getName());
						String fname = f.getName();
						pro_img = "Images"+File.separator+fname;
						item.write(new File("C:\\Users\\SOHAM DAS\\eclipse-workspace\\mvc_ecomm_project\\src\\main\\webapp\\"+pro_img));	
					}
					pro_id = Integer.parseInt(multipart.get(0).getString());
					pro_name= multipart.get(1).getString();
					pro_desp = multipart.get(2).getString();
					pro_price = Integer.parseInt(multipart.get(3).getString());
					pw.print(pro_id);
					pw.print("<br>");
					pw.print(pro_name);
					pw.print("<br>");
					pw.print(pro_desp);
					pw.print("<br>");
					pw.print(pro_price);
					pw.print("<br>");
					pw.print(pro_img);
				}
			
			
				admin_pojo_product ap = new admin_pojo_product(pro_id,pro_name,pro_desp,pro_price,pro_img);
				boolean b1 = admin_model.Insert(ap);
				
				if(b1)
				{
					response.sendRedirect("admin_panel/index.jsp");
				}
				else
				{
					response.sendRedirect("admin_panel/index.jsp");
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		
		
	}

}
