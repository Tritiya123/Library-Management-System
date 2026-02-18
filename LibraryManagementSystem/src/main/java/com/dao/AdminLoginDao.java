package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.beans.AdminBean;
import com.conn.DBConnection;

public class AdminLoginDao {
	private AdminBean ab=null;
	
	public AdminBean adminLogin(String aname,String apass) 
    {
    	try {
    		Connection con = DBConnection.getConnection();
    		PreparedStatement ps = con.prepareStatement("select * from user63 where aname = ? and apass = ?");
			ps.setString(1, apass);
			 ResultSet rs = ps.executeQuery();
			 
			 if(rs.next()) {
				 ab = new AdminBean(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
			 }
			
			 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	return ab;
    }
    }


