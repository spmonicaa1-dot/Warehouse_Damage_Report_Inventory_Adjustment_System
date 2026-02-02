package com.warehouse.app;

import java.sql.Date;
import java.util.Scanner;
import com.warehouse.bean.Item;
import com.warehouse.service.InventoryService;
import com.warehouse.util.ActiveDamageReportsException;
import com.warehouse.util.InsufficientStockException;
import com.warehouse.util.ValidationException;

public class WarehouseMain {

    private static InventoryService inventoryService;

    public static void main(String[] args) {
        inventoryService = new InventoryService();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Warehouse Damage & Inventory Console ---");

        
        System.out.println("\n[Test 1] Adding New Item...");
        try {
            Item it = new Item();
            it.setItemCode("ITM200");
            it.setItemDescription("Safety Helmet");
            it.setUnitOfMeasure("PCS");
            it.setUnitPrice(450.00);
            it.setOnHandQuantity(100.00);
            it.setTotalDamagedQuantity(0.00);

            boolean r = inventoryService.addNewItem(it);
            System.out.println(r ? "SUCCESS: ITEM ADDED" : "FAILED: Item already exists or DB error");
        } catch (ValidationException e) {
            System.out.println("Validation Error: Invalid Input Data");
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
            e.printStackTrace(); 
        }

        System.out.println("\n[Test 2] Logging Damage...");
        try {
            
            Date today = new Date(System.currentTimeMillis());
            
            boolean r = inventoryService.logDamage("ITM2001", today, "Rohit", "BREAKAGE", 5.00);
            System.out.println(r ? "SUCCESS: DAMAGE LOGGED" : "FAILED: Could not log damage");
        } catch (InsufficientStockException e) {
            System.out.println("Stock Error: Not enough items on hand");
        } catch (ValidationException e) {
            System.out.println("Validation Error: Invalid Input");
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n[Test 3] Attempting to Remove Item...");
        try {
            boolean r = inventoryService.removeItem("ITM2001");
            System.out.println(r ? "SUCCESS: ITEM REMOVED" : "FAILED: Item not found or DB error");
        } catch (ActiveDamageReportsException e) {
            System.out.println("SUCCESS (Expected): Removal Blocked - Active Damage Reports Exist");
        } catch (ValidationException e) {
            System.out.println("Validation Error: Invalid Item Code");
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
            e.printStackTrace();
        }

        sc.close();
        System.out.println("\n--- End of Console Test ---");
    }
}