/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//* * This file manages the linked list operations: 
// * Adding, Deleting, Searching, and Sorting.

public class InventoryLinkedList {

    // This is the head of the list
    public InventoryNode head;

    // 1 where we can add the method
    public void add(InventoryRecord record) {
        InventoryNode newNode = new InventoryNode(record);

        if (head == null) {
            head = newNode;
        } else {
            InventoryNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // 2. where we can delete a method
    public boolean delete(String targetEngine) {
        if (head == null) return false;

        // If the node to delete is the head
        if (head.data.engineNumber.equals(targetEngine)) {
            head = head.next;
            return true;
        }

        // we can search through out the list
        InventoryNode current = head;
        while (current.next != null) {
            if (current.next.data.engineNumber.equals(targetEngine)) {
                current.next = current.next.next; // Unlink it
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // 3. another method  for search 
    public InventoryRecord search(String targetEngine) {
        InventoryNode current = head;
        while (current != null) {
            if (current.data.engineNumber.equals(targetEngine)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // --- 4. this is the sory method by brand
    public void sortByBrand() {
        // If list is empty or has 1 item, no need to sort
        if (head == null || head.next == null) return;

        boolean swapped;
        InventoryNode current;
        InventoryNode lastPtr = null; // Optimization: Don't check the sorted end part

        do {
            swapped = false;
            current = head;

            while (current.next != lastPtr) {
                // Get the two brands to compare
                String brand1 = current.data.brand;
                String brand2 = current.next.data.brand;

                // Compare: if brand1 is "greater" (alphabetically after) brand2, swap them
                if (brand1.compareToIgnoreCase(brand2) > 0) {
                    // Swap the DATA inside the nodes (Easier than moving nodes)
                    InventoryRecord temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    
                    swapped = true;
                }
                current = current.next;
            }
            // Mark the last node as sorted
            lastPtr = current;
        } while (swapped);
    }

    // --- 5. another method for display!
    public void display() {
        System.out.println("-----------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-10s | %-10s | %-15s | %-10s |\n", 
                "Date", "Label", "Brand", "Engine #", "Status");
        System.out.println("-----------------------------------------------------------------------------");
        
        InventoryNode current = head;
        while (current != null) {
            // Ensure InventoryRecord has a correct toString() method!
            System.out.println(current.data.toString());
            current = current.next;
        }
        System.out.println("-----------------------------------------------------------------------------");
    }
}