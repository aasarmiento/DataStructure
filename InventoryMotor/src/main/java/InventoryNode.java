/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author abigail
 */

public class InventoryNode {
    public InventoryRecord data;
    public InventoryNode next;

    public InventoryNode(InventoryRecord data) {
        this.data = data;
        this.next = null;
    }
}