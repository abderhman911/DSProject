/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ds_project;

/**
 *
 * @author cavo center
 */

public class Order {

// Private Attributes
private int orderId;
private int[] productIds;
private String[] itemNames;
private int[] quantities;
private int[] unitPrices;
private int itemCount;
private int totalAmount;

// Constructor
public Order(int orderId, int itemCount) {
    this.orderId = orderId;
    this.itemCount = itemCount;

    productIds = new int[itemCount];
    itemNames = new String[itemCount];
    quantities = new int[itemCount];
    unitPrices = new int[itemCount];

    totalAmount = 0;
}

// Add Item
public void addItem(int index, int productId,
                    String name, int qty, int price) {

    productIds[index] = productId;
    itemNames[index] = name;
    quantities[index] = qty;
    unitPrices[index] = price;

    totalAmount += qty * price;
}

// Get Order ID
public int getOrderId() {
    return orderId;
}

// Get Total Amount
public int getTotalAmount() {
    return totalAmount;
}

// Check if Order Contains a Product
public boolean containsProduct(int productId) {

    for (int i = 0; i < itemCount; i++) {
        if (productIds[i] == productId) {
            return true;
        }
    }

    return false;
}

// Print Order Receipt
public void printReceipt() {

    System.out.println("================================");
    System.out.println("          ORDER RECEIPT         ");
    System.out.println("================================");

    System.out.println("Order ID: " + orderId);

    System.out.println("--------------------------------");
    System.out.printf("%-20s %-5s %-10s%n",
                      "Product", "Qty", "Price");

    System.out.println("--------------------------------");

    for (int i = 0; i < itemCount; i++) {

        System.out.printf("%-20s %-5d %-10d%n",
                          itemNames[i],
                          quantities[i],
                          unitPrices[i]);

        System.out.println("Subtotal: "
                + (quantities[i] * unitPrices[i]));
    }

    System.out.println("--------------------------------");
    System.out.println("Total Amount: " + totalAmount);
    System.out.println("================================");
}
}