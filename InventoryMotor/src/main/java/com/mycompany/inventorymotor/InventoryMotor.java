/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventorymotor;



public class InventoryMotor {
    // We get this from MotorPh inventory google sheet
    String date;
    String stockLabel;
    String brand;
    String engineNumber;
    String status;

    // Constructor to initialize the object getter setter
    public InventoryMotor(String date, String label, String brand, String engineNum, String status) {
        this.date = date;
        this.stockLabel = label;
        this.brand = brand;
        this.engineNumber = engineNum;
        this.status = status;
    }

    // This method will show the data into a clean table row to make it organize
    @Override
    public String toString() {
        // | Date       | Label      | Brand      | Engine Number   | Status     |
        return String.format("| %-10s | %-10s | %-10s | %-15s | %-10s |", 
            date, stockLabel, brand, engineNumber, status);
    }
}



