package com.pluralsight.models;

public class product {
    private  int id;
    private  String productName;
    private  int supplierID;
    private  int categoryID;
    private String quantityPerUnit;
    private double unitePrice;
    private int unitsInStock;
    private int unitsOnOrder;
    private int reorderLevel;
    private boolean discontinued;


    public int getUnitsInStock() {
        return unitsInStock;
    }

    public void setUnitsInStock(int unitsInStock) {
        this.unitsInStock = unitsInStock;
    }

    public product(int id, String productName, int supplierID, int categoryID,
                   String quantityPerUnit, double unitePrice, int unitsInStock, int unitsOnOrder,
                   boolean discontinued, int reorderLevel) {

        this.id = id;
        this.productName = productName;
        this.supplierID = supplierID;
        this.categoryID = categoryID;
        this.quantityPerUnit = quantityPerUnit;
        this.unitePrice = unitePrice;
        this.unitsInStock = unitsInStock;
        this.unitsOnOrder = unitsOnOrder;
        this.discontinued = discontinued;
        this.reorderLevel = reorderLevel;
    }

    public double getUnitePrice() {
        return unitePrice;
    }

    public void setUnitePrice(double unitePrice) {
        this.unitePrice = unitePrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getSupplierID() {
        return supplierID;
    }

    public void setSupplierID(int supplierID) {
        this.supplierID = supplierID;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getQuantityPerUnit() {
        return quantityPerUnit;
    }

    public void setQuantityPerUnit(String quantityPerUnit) {
        this.quantityPerUnit = quantityPerUnit;
    }

    public int getUnitsOnOrder() {
        return unitsOnOrder;
    }

    public void setUnitsOnOrder(int unitsOnOrder) {
        this.unitsOnOrder = unitsOnOrder;
    }

    public boolean isDiscontinued() {
        return discontinued;
    }

    public void setDiscontinued(boolean discontinued) {
        this.discontinued = discontinued;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }
    @Override
    public String toString() {
        return "Product ID: " + id +
                ", Product Name: " + productName +
                ", Supplier ID: " + supplierID +
                ", Category ID: " + categoryID +
                ", Quantity Per Unit: " + quantityPerUnit +
                ", Unit Price: $" + unitePrice +
                ", Unit in Stock: " + unitsInStock +
                ", Units On Order: " + unitsOnOrder +
                ", Reorder Level: " + reorderLevel +
                ", Discontinued: " + discontinued;
    }


    public static class CustomerDOA {

    }
}

