package com.warehouse.bean;

import java.util.Date;

public class DamageReport {
 private int damageID;
 private String itemCode;
 private Date reportDate;
 private String reportedBy;
 private String reason;
 private double damagedQuantity;
 private String status;
 
public DamageReport(int damageID, String itemCode, Date reportDate, String reportedBy, String reason,
		double damagedQuantity, String status) {
	super();
	this.damageID = damageID;
	this.itemCode = itemCode;
	this.reportDate = reportDate;
	this.reportedBy = reportedBy;
	this.reason = reason;
	this.damagedQuantity = damagedQuantity;
	this.status = status;
}
public int getDamageID() {
	return damageID;
}
public void setDamageID(int damageID) {
	this.damageID = damageID;
}
public String getItemCode() {
	return itemCode;
}
public void setItemCode(String itemCode) {
	this.itemCode = itemCode;
}
public java.sql.Date getReportDate() {
	return (java.sql.Date) reportDate;
}
public void setReportDate(Date reportDate) {
	this.reportDate = reportDate;
}
public String getReportedBy() {
	return reportedBy;
}
public void setReportedBy(String reportedBy) {
	this.reportedBy = reportedBy;
}
public String getReason() {
	return reason;
}
public void setReason(String reason) {
	this.reason = reason;
}
public double getDamagedQuantity() {
	return damagedQuantity;
}
public void setDamagedQuantity(double damagedQuantity) {
	this.damagedQuantity = damagedQuantity;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

 
}
