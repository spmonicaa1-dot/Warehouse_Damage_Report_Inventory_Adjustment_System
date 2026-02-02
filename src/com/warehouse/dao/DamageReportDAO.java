package com.warehouse.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.warehouse.bean.DamageReport;
import com.warehouse.util.DBUtil;

public class DamageReportDAO {

	public int generateDamageID() {
	    
	    String query = "SELECT DAMAGE_SEQ.NEXTVAL FROM dual";
	    
	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        con = DBUtil.getDBConnection(); 
	        ps = con.prepareStatement(query);
	        rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } 
	    
	    throw new RuntimeException("Unable to generate Damage_ID");
	}
public boolean recordDamageReport(DamageReport report)
{
	String query="INSERT INTO DAMAGE_REPORT_TBL VALUES(?,?,?,?,?,?,?)";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, report.getDamageID());
		ps.setString(2, report.getItemCode());
		ps.setDate(3, report.getReportDate());
		ps.setString(4, report.getReportedBy());
		ps.setString(5, report.getReason());
		ps.setDouble(6, report.getDamagedQuantity());
		ps.setString(7,report.getStatus());
		int rows = ps.executeUpdate();
		return rows>0;
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}
public boolean updateDamageStatus(int damageID,String status)
{
	String query="UPDATE DAMAGE_REPORT_TBL SET STATUS=? WHERE DAMAGE_ID =?";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps =con.prepareStatement(query);
		ps.setString(1, status);
		ps.setInt(2, damageID);
		int row = ps.executeUpdate();
		return row>0;
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}
public List<DamageReport> findDamageReportsByItem(String itemCode)
{
	String query ="SELECT * FROM DAMAGE_REPORT_TBL WHERE ITEM_CODE=?";
	try
	{
		Connection con =DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, itemCode);
		ResultSet rs = ps.executeQuery();
		List<DamageReport> ans =new ArrayList<>();
		while(rs.next())
		{
			DamageReport dr = new DamageReport(0, query, null, query, query, 0, query);
			dr.setDamageID(rs.getInt("DAMAGE_ID"));
			dr.setItemCode(rs.getString("ITEM_CODE"));
			dr.setReportDate(rs.getDate("REPORT_DATE"));
			dr.setReportedBy(rs.getString("REPORTED_BY"));
			dr.setReason(rs.getString("REASON"));
			dr.setDamagedQuantity(rs.getDouble("DAMAGED_QUANTITY"));
			dr.setStatus(rs.getString("STATUS"));
			ans.add(dr);
		}
		return ans;
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
}
public DamageReport findDamageReportsByID(int damageID)
{
	String query ="SELECT * FROM DAMAGE_REPORT_TBL WHERE DAMAGE_ID=?";
	try
	{
		Connection con =DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, damageID);
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			DamageReport dr = new DamageReport(0, query, null, query, query, 0, query);
			dr.setDamageID(rs.getInt("DAMAGE_ID"));
			dr.setItemCode(rs.getString("ITEM_CODE"));
			dr.setReportDate(rs.getDate("REPORT_DATE"));
			dr.setReportedBy(rs.getString("REPORTED_BY"));
			dr.setReason(rs.getString("REASON"));
			dr.setDamagedQuantity(rs.getDouble("DAMAGED_QUANTITY"));
			dr.setStatus(rs.getString("STATUS"));
			return dr;
		}
		
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
}
public List<DamageReport> findActiveDamageReportsByItem(String itemCode)
{
	String query= "SELECT * FROM DAMAGE_REPORT_TBL WHERE ITEM_CODE =? AND STATUS IN ('OPEN','CONFIRMED')";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1,itemCode);
		ResultSet rs = ps.executeQuery();
		List<DamageReport> ans =new ArrayList<>();
		while(rs.next())
		{
			DamageReport dr = new DamageReport(0, query, null, query, query, 0, query);
			dr.setDamageID(rs.getInt("DAMAGE_ID"));
			dr.setItemCode(rs.getString("ITEM_CODE"));
			dr.setReportDate(rs.getDate("REPORT_DATE"));
			dr.setReportedBy(rs.getString("REPORTED_BY"));
			dr.setReason(rs.getString("REASON"));
			dr.setDamagedQuantity(rs.getDouble("DAMAGED_QUANTITY"));
			dr.setStatus(rs.getString("STATUS"));
			ans.add(dr);
		}
		return ans;
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
}

public void beginTransaction() {
	// TODO Auto-generated method stub
	 try {
	        Connection con = DBUtil.getDBConnection();
			con.setAutoCommit(false);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
}

public void commitTransaction() {
	// TODO Auto-generated method stub
	Connection con = DBUtil.getDBConnection();
	try
	{
		con.commit();
		con.setAutoCommit(true);
		con.close();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	
}

public void rollbackTransaction() {
	// TODO Auto-generated method stub
	Connection con = DBUtil.getDBConnection();
	try
	{
		con.rollback();
		con.setAutoCommit(true);
		con.close();
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
}

}
