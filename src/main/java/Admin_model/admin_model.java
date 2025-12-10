package Admin_model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Connection_pack.My_Db_Connection;

public class admin_model {
	

	public static boolean Fetch(admin_pojo ap) {
		// TODO Auto-generated method stub
		try
		{
			Connection con = My_Db_Connection.getcon();
			String sql = "select * from login where username=? and password=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, ap.getS1());
			ps.setString(2, ap.getS2());
			
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}
	
	public static ArrayList<admin_pojo_product> getAll()
	{
		ArrayList <admin_pojo_product> lst = new ArrayList<admin_pojo_product>();
		try
		{
			Connection con = My_Db_Connection.getcon();
			String sql = "select * from admin_product";
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next())
			{
				admin_pojo_product all = new admin_pojo_product(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getString(5));
				lst.add(all);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return lst;
	}
	
	public static admin_pojo_product getId(int id)
	{
		admin_pojo_product lst = null;
		try
		{
			Connection con = My_Db_Connection.getcon();
			String sql = "select * from admin_product where product_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				lst = new admin_pojo_product(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getString(5));
				
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return lst;
		
	}

	public static boolean Insert(admin_pojo_product ap) {
		// TODO Auto-generated method stub
		try
		{
		Connection con = My_Db_Connection.getcon();
		String sql = "insert into admin_product values(?,?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setInt(1, ap.s3);
		ps.setString(2, ap.s1);
		ps.setString(3, ap.s2);
		ps.setInt(4, ap.s4);
		ps.setString(5, ap.s5);
		
		int x = ps.executeUpdate();
		if(x>0)
		{
			return true;
		}
		else
		{
			return false;
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}

	public static boolean Delete(String a) {
		// TODO Auto-generated method stub
		try
		{
			Connection con = My_Db_Connection.getcon();
			String sql = "delete from admin_product where product_id = (?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, a);
			int x = ps.executeUpdate();
			
			
			if(x>0)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
		
	}

	public static boolean Update(int pro_id, String pro_name, String pro_desp, int pro_price) {
		// TODO Auto-generated method stub
		try
		{
		Connection con = My_Db_Connection.getcon();
		String sql = "update admin_product set product_name=?,product_description=?,product_price=? where product_id=?";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, pro_name);
		ps.setString(2, pro_desp);
		ps.setInt(3, pro_price);
		ps.setInt(4, pro_id);
		
		
		int x = ps.executeUpdate();
		if(x>0)
		{
			return true;
		}
		else
		{
			return false;
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}

	public static boolean Update_only_img(int pro_id, String pro_img) {
		// TODO Auto-generated method stub
		try
		{
		Connection con = My_Db_Connection.getcon();
		String sql = "update admin_product set product_image=? where product_id=?";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, pro_img);
		ps.setInt(2, pro_id);
		
		
		int x = ps.executeUpdate();
		if(x>0)
		{
			return true;
		}
		else
		{
			return false;
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return false;
	}
	
}
