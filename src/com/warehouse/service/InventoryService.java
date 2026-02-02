package com.warehouse.service;

import java.sql.Date;
import java.util.List;

import com.warehouse.bean.DamageReport;
import com.warehouse.bean.Item;
import com.warehouse.dao.DamageReportDAO;
import com.warehouse.dao.ItemDAO;
import com.warehouse.util.ActiveDamageReportsException;
import com.warehouse.util.InsufficientStockException;
import com.warehouse.util.ValidationException;

public class InventoryService {
    ItemDAO it = new ItemDAO();
    DamageReportDAO dr = new DamageReportDAO();

    public Item viewItemDetails(String itemCode)
    {
        if(itemCode == null || itemCode.trim().isEmpty())
        {
            return null;
        }

        return it.findItem(itemCode);    
    }

    public List<Item> viewAllItems()
    {
        return it.viewAllItems();
    }

    public boolean addNewItem(Item item) throws ValidationException
    {
        if(item == null ||
           item.getItemCode() == null || item.getItemCode().trim().isEmpty() ||
           item.getItemDescription() == null || item.getItemDescription().trim().isEmpty() ||
           item.getUnitOfMeasure() == null || item.getUnitOfMeasure().trim().isEmpty() ||
           item.getUnitPrice() <= 0 ||
           item.getOnHandQuantity() < 0)
        {
            throw new ValidationException();
        }

        Item unique = it.findItem(item.getItemCode());
        if(unique != null)
        {
            throw new ValidationException();
        }

        item.setTotalDamagedQuantity(0);
        return it.insertItem(item);
    }

    public boolean removeItem(String itemCode)
            throws ValidationException, ActiveDamageReportsException
    {
        if(itemCode == null || itemCode.trim().isEmpty())
        {
            throw new ValidationException();
        }

        int report = dr.findActiveDamageReportsByItem(itemCode).size();
        if(report > 0)
        {
            throw new ActiveDamageReportsException();
        }

        return it.deleteItem(itemCode);
    }

    public boolean logDamage(String itemCode,
                             Date reportDate,
                             String reportedBy,
                             String reason,
                             double damagedQuantity)
            throws ValidationException, InsufficientStockException
    {
        if(itemCode == null || itemCode.trim().isEmpty() ||
           reportedBy == null || reportedBy.trim().isEmpty() ||
           reportDate == null ||
           damagedQuantity <= 0)
        {
            throw new ValidationException();
        }

        Item i = it.findItem(itemCode);
        if(i == null)
        {
            return false;
        }

        if(damagedQuantity > i.getOnHandQuantity())
        {
            throw new InsufficientStockException();
        }

        try
        {
            dr.beginTransaction();

            int damageID = dr.generateDamageID();
            DamageReport report = new DamageReport(
                    damageID,
                    itemCode,
                    reportDate,
                    reportedBy,
                    reason,
                    damagedQuantity,
                    "OPEN"
            );

            boolean damage = dr.recordDamageReport(report);

            double newOnHand = i.getOnHandQuantity() - damagedQuantity;
            double newTotalDamaged =
                    i.getTotalDamagedQuantity() + damagedQuantity;

            boolean update =
                    it.updateQuantities(itemCode, newOnHand, newTotalDamaged);

            if(damage && update)
            {
                dr.commitTransaction();
                return true;
            }
            else
            {
                dr.rollbackTransaction();
                return false;
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
            dr.rollbackTransaction();
            return false;
        }
    }

    public boolean resolveDamageReport(int damageID,
                                       String resolutionAction)
            throws ValidationException
    {
        if(damageID <= 0)
        {
            throw new ValidationException();
        }

        if(resolutionAction == null ||
           resolutionAction.trim().isEmpty())
        {
            throw new ValidationException();
        }

        if(!resolutionAction.equalsIgnoreCase("REVERSE") &&
           !resolutionAction.equalsIgnoreCase("CONFIRMED"))
        {
            throw new ValidationException();
        }

        DamageReport report =
                dr.findDamageReportsByID(damageID);

        if(report == null)
        {
            return false;
        }

        if(report.getStatus().equalsIgnoreCase("REVERSED") ||
           report.getStatus().equalsIgnoreCase("CONFIRMED"))
        {
            return false;
        }

        try
        {
            Item i = it.findItem(report.getItemCode());
            if(i == null)
            {
                return false;
            }

            dr.beginTransaction();

            if(resolutionAction.equalsIgnoreCase("REVERSE"))
            {
                double newOnHand =
                        i.getOnHandQuantity() +
                        report.getDamagedQuantity();

                double newTotalDamaged =
                        i.getTotalDamagedQuantity() -
                        report.getDamagedQuantity();

                it.updateQuantities(
                        report.getItemCode(),
                        newOnHand,
                        newTotalDamaged
                );

                dr.updateDamageStatus(damageID, "REVERSED");
            }
            else if(resolutionAction.equalsIgnoreCase("CONFIRMED"))
            {
                dr.updateDamageStatus(
                        report.getDamageID(),
                        "CONFIRMED"
                );
            }

            dr.commitTransaction();
            return true;
        }
        catch(Exception e)
        {
            e.printStackTrace();
            dr.rollbackTransaction();
            return false;
        }
    }
}
