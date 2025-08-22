
package com.mycompany.oop_shopping;

public class Electronics extends Product implements Discountable {
    private String brand;
    private int warrantyYears;

    public Electronics(int id, String name, double price, String brand, int warrantyYears) {
        super(id, name, price);
        this.brand = brand;
        this.warrantyYears = warrantyYears;
    }

    public String getBrand() { return brand; }
    public int getWarrantyYears() { return warrantyYears; }

    public void setBrand(String brand) { this.brand = brand; }
    public void setWarrantyYears(int warrantyYears) { this.warrantyYears = warrantyYears; }

    @Override
    public String getDetails() {
        return "Electronics [ID=" + getId() + ", Name=" + getName() + ", Price=" + getPrice()
               + ", Brand=" + brand + ", Warranty=" + warrantyYears + " years]";
    }

    @Override
    public void applyDiscount(double percent) {
        double discountedPrice = getPrice() - (getPrice() * percent / 100);
        setPrice(discountedPrice);
    }
}
