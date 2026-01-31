/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.inventorymotor;

public class Main {
    public static void main(String[] args) {
        // 1. Create an object (Build the motorcycle record)
        InventoryMotor myBike = new InventoryMotor("2/1/2023", "Old", "Honda", "142QVTSIUR", "On-hand");

        // 2. Print the header
        System.out.println("-----------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-10s | %-15s | %-10s |\n", "Date", "Label", "Brand", "Engine #", "Status");
        System.out.println("-----------------------------------------------------------------------------");

        // 3. Print the data using your toString() method
        System.out.println(myBike.toString());
        System.out.println("-----------------------------------------------------------------------------");
    }
}

