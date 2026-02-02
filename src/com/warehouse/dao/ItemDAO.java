package com.warehouse.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.warehouse.bean.Item;
import com.warehouse.util.DBUtil;

public class ItemDAO {
public Item findItem(String itemCode)
{
	String query = "SELECT * FROM ITEM_TBL WHERE ITEM_CODE = ?";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, itemCode);
		ResultSet rs = ps.executeQuery();
		if(rs.next())
		{
			Item it = new Item();
			it.setItemCode(rs.getString("ITEM_CODE"));
			it.setItemDescription(rs.getString("ITEM_DESCRIPTION"));
			it.setUnitOfMeasure(rs.getString("UNIT_OF_MEASURE"));
			it.setUnitPrice(rs.getDouble("UNIT_PRICE"));
			it.setOnHandQuantity(rs.getDouble("ON_HAND_QUANTITY"));
			it.setTotalDamagedQuantity(rs.getDouble("TOTAL_DAMAGED_QUANTITY"));
			return it;
		}
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return null;
}
public List<Item>viewAllItems()
{
	List<Item> items =new ArrayList<>();
	String query = "SELECT * FROM ITEM_TBL";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		
		ResultSet rs = ps.executeQuery();
		
		while(rs.next())
		{

			Item it = new Item();
			it.setItemCode(rs.getString("ITEM_CODE"));
			it.setItemDescription(rs.getString("ITEM_DESCRIPTION"));
			it.setUnitOfMeasure(rs.getString("UNIT_OF_MEASURE"));
			it.setUnitPrice(rs.getDouble("UNIT_PRICE"));
			it.setOnHandQuantity(rs.getDouble("ON_HAND_QUANTITY"));
			it.setTotalDamagedQuantity(rs.getDouble("TOTAL_DAMAGED_QUANTITY"));
			items.add(it);
		}
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return items;
	
}
public boolean insertItem(Item item)
{
	String query = "INSERT INTO ITEM_TBL VALUES (?,?,?,?,?,?)";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps =con.prepareStatement(query);
		ps.setString(1, item.getItemCode());
		ps.setString(2, item.getItemDescription());
		ps.setString(3,item.getUnitOfMeasure());
		ps.setDouble(4, item.getUnitPrice());
		ps.setDouble(5, item.getOnHandQuantity());
		ps.setDouble(6, item.getTotalDamagedQuantity());
		int rows = ps.executeUpdate();
		return rows >0;
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}
public boolean updateQuantities(String itemCode,double newOnHand,double newTotalDamaged)
{
	String query ="UPDATE ITEM_TBL SET ON_HAND_QUANTITY =?,TOTAL_DAMAGED_QUANTITY=? WHERE ITEM_CODE=?";
	try
	{
		Connection con = DBUtil.getDBConnection();
	    PreparedStatement ps =con.prepareStatement(query);
	    ps.setDouble(1, newOnHand);
	    ps.setDouble(2, newTotalDamaged);
	    ps.setString(3, itemCode);
	    int rows =ps.executeUpdate();
	    return rows>0;
	    
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}
public boolean deleteItem(String itemCode)
{
	String query = "DELETE FROM ITEM_TBL WHERE ITEM_CODE =?";
	try
	{
		Connection con = DBUtil.getDBConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, itemCode);
		int rows = ps.executeUpdate();
		return rows>0;
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return false;
}
}
