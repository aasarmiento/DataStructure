/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author abigail
 */
public class InventoryRecord {
    // 1. Define the variables (Data fields)
    String date;
    String stockLabel;
    String brand;
    String engineNumber; 
    String status;

    // 2. Constructor
    public InventoryRecord(String date, String label, String brand, String engineNum, String status) {
        this.date = date;
        this.stockLabel = label;
        this.brand = brand;
        this.engineNumber = engineNum;
        this.status = status;
    }

    // 3. Display format
    @Override
    public String toString() {
        return String.format("| %-10s | %-10s | %-10s | %-15s | %-10s |", 
            date, stockLabel, brand, engineNumber, status);
    }
}
