package Client_model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Connection_pack.My_Db_Connection;

public class client_model {

	public static boolean Insert(sign_up_pojo sp) {
		// TODO Auto-generated method stub
		try
		{
		Connection con = My_Db_Connection.getcon();
		String sql = "insert into sign_up values(?,?,?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(sql);
				
		ps.setString(1, sp.name);
		ps.setString(2, sp.address);
		ps.setString(3, sp.email_id);
		ps.setLong(4, sp.phn_no);
		ps.setString(5, sp.user_name);
		ps.setString(6, sp.pass_word);
		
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

	public static boolean Fetch(String username, String password) {
		// TODO Auto-generated method stub
		try
		{
		Connection con = My_Db_Connection.getcon();
		String sql = "select* from sign_up where username=? and password=?";
		PreparedStatement ps = con.prepareStatement(sql);
		
		
		ps.setString(1, username);
		ps.setString(2, password);
		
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

}
