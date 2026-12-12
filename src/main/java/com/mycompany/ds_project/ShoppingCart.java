/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ds_project;

/**
 *
 * @author cavo center
 */
public class ShoppingCart {
private CartNode head;
private int itemCount;

// Constructor
public ShoppingCart() {
    head = null;
    itemCount = 0;
}

// Add item to cart
public boolean addItem(Product product, int quantity) {

    if (product == null || quantity <= 0) {
        return false;
    }

    CartNode current = head;

    while (current != null) {

        if (current.productId == product.getProductId()) {

            if (current.quantity + quantity > product.getStock()) {
                return false;
            }

            current.quantity += quantity;
            return true;
        }

        current = current.next;
    }

    if (quantity > product.getStock()) {
        return false;
    }

    CartNode newNode =
        new CartNode(product.getProductId(), quantity);

    if (head == null) {
        head = newNode;
    } else {
        current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    itemCount++;
    return true;
}

// Remove item from cart
public boolean removeItem(int productId) {

    if (head == null) {
        return false;
    }

    if (head.productId == productId) {
        head = head.next;
        itemCount--;
        return true;
    }

    CartNode current = head;

    while (current.next != null) {

        if (current.next.productId == productId) {
            current.next = current.next.next;
            itemCount--;
            return true;
        }

        current = current.next;
    }

    return false;
}

// Check if cart contains product
public boolean contains(int productId) {

    CartNode current = head;

    while (current != null) {

        if (current.productId == productId) {
            return true;
        }

        current = current.next;
    }

    return false;
}

// Return head
public CartNode getHead() {
    return head;
}

// Check if cart is empty
public boolean isEmpty() {
    return head == null;
}

// Return number of items
public int count() {
    return itemCount;
}

// Clear cart
public void clear() {
    head = null;
    itemCount = 0;
}

// Display cart
public void display(ProductHashTable catalog) {

    if (isEmpty()) {
        System.out.println("Shopping Cart is Empty!");
        return;
    }

    CartNode current = head;
    int total = 0;

    System.out.println("\n===== SHOPPING CART =====");

    while (current != null) {

        Product product =
            catalog.search(current.productId);

        if (product != null) {

            int subtotal =
                product.getPrice() * current.quantity;

            System.out.println(
                "Product: " + product.getName()
            );

            System.out.println(
                "Price: " + product.getPrice()
            );

            System.out.println(
                "Quantity: " + current.quantity
            );

            System.out.println(
                "Subtotal: " + subtotal
            );

            System.out.println("----------------------");

            total += subtotal;
        }

        current = current.next;
    }

    System.out.println("Total Amount: " + total);
}    
}
