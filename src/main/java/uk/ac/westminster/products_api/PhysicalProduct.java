package uk.ac.westminster.products_api;

import java.io.Serializable;

/**
 * A PhysicalProduct IS-A Product because every physical product
 * is a type of product sold by the shop.
 *
 * A ShoppingCart HAS-A Product because a shopping cart contains products.
 */

public class PhysicalProduct extends Product implements Discountable {

    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    public PhysicalProduct() {}        // No-arg constructor

    // Full constructor
    public PhysicalProduct(long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice = price;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + weightKg + " kg";
    }

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice()*(1-capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
