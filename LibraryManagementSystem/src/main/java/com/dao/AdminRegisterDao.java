package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.beans.AdminBean;
import com.conn.DBConnection;




public class AdminRegisterDao {
        public int adminRegister(AdminBean ab) 
        {
       try {
        	Connection con = DBConnection.getConnection();
        	PreparedStatement ps = con.prepareStatement("insert into user63 values(?,?,?,?,?,?)");
        	ps.setString(1, ab.getaName());
        	ps.setString(2, ab.getaPass());
        	ps.setString(3, ab.getaFName());
        	ps.setString(4, ab.getaLName());
        	ps.setString(5, ab.getaMailId());
        	ps.setString(6, ab.getaPhNo());
       
       
       return ps.executeUpdate();
       }
        catch(Exception e)
        {
        	System.out.println(e);
        }
       
        return 0;
        	
        }
        
}
