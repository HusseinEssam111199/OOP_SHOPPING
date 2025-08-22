
package com.mycompany.oop_shopping;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class ShoppingCart {
    private List<CartItem> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    public void removeItem(int productId) {
        Iterator<CartItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getProduct().getId() == productId) {
                iterator.remove();
                break;
            }
        }
    }

    public void viewCart() {
        System.out.println("Cart Contents:");
        for (CartItem item : items) {
            System.out.println(item.getProduct().getDetails() + " | Quantity: " + item.getQuantity()
                               + " | Total: " + item.getTotalPrice());
        }
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }
}

