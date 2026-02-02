package com.warehouse.bean;

public class Item {
private String itemCode;
private String itemDescription;
private String unitOfMeasure;
private double unitPrice;
private double onHandQuantity;
private double totalDamagedQuantity;
public String getItemCode() {
	return itemCode;
}
public void setItemCode(String itemCode) {
	this.itemCode = itemCode;
}
public String getItemDescription() {
	return itemDescription;
}
public void setItemDescription(String itemDescription) {
	this.itemDescription = itemDescription;
}
public String getUnitOfMeasure() {
	return unitOfMeasure;
}
public void setUnitOfMeasure(String unitOfMeasure) {
	this.unitOfMeasure = unitOfMeasure;
}
public double getUnitPrice() {
	return unitPrice;
}
public void setUnitPrice(double unitPrice) {
	this.unitPrice = unitPrice;
}
public double getOnHandQuantity() {
	return onHandQuantity;
}
public void setOnHandQuantity(double onHandQuantity) {
	this.onHandQuantity = onHandQuantity;
}
public double getTotalDamagedQuantity() {
	return totalDamagedQuantity;
}
public void setTotalDamagedQuantity(double totalDamagedQuantity) {
	this.totalDamagedQuantity = totalDamagedQuantity;
}

}
