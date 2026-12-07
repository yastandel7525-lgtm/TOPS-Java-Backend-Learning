
package com.canteendesk.model;

public class OrderLine {

    private String studentName;
    private String itemName;
    private int quantity;
    private double unitPrice;

    public OrderLine() {

    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

  
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

   
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

  
    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

  
    public double getLineTotal() {
        return quantity * unitPrice;
    }

 
    public double getGst() {
        return getLineTotal() * 0.05;
    }


    public double getGrandTotal() {
        return getLineTotal() + getGst();
    }
}
