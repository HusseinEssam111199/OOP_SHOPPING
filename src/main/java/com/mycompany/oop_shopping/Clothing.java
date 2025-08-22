
package com.mycompany.oop_shopping;

public class Clothing extends Product implements Discountable {
    private String size;
    private String fabric;

    public Clothing(int id, String name, double price, String size, String fabric) {
        super(id, name, price);
        this.size = size;
        this.fabric = fabric;
    }

    public String getSize() { return size; }
    public String getFabric() { return fabric; }

    public void setSize(String size) { this.size = size; }
    public void setFabric(String fabric) { this.fabric = fabric; }

    @Override
    public String getDetails() {
        return "Clothing [ID=" + getId() + ", Name=" + getName() + ", Price=" + getPrice()
               + ", Size=" + size + ", Fabric=" + fabric + "]";
    }

    @Override
    public void applyDiscount(double percent) {
        double discountedPrice = getPrice() - (getPrice() * percent / 100);
        setPrice(discountedPrice);
    }
}
