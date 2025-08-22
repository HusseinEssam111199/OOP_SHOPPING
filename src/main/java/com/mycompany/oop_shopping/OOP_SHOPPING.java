package com.mycompany.oop_shopping;

public class OOP_SHOPPING {
    public static void main(String[] args) {
        // Create products
        Electronics laptop = new Electronics(1, "Laptop", 5000.0, "Dell", 2);
        Electronics washingmachine = new Electronics(2, "Washing Machine", 25000.0, "Zanussi", 2);
        Clothing tshirt = new Clothing(2, "T-Shirt", 85.0, "L", "Cotton");

        // Apply discounts
        laptop.applyDiscount(10);   // 10% off
        washingmachine.applyDiscount(15); // 15% off
        tshirt.applyDiscount(10);    // 10% off

        // Create shopping cart
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(laptop, 2);
        cart.addItem(washingmachine, 2);
        cart.addItem(tshirt, 3);

        // View cart and total
        cart.viewCart();
        System.out.println("Final Total: " + cart.getTotalAmount());
    }
}

