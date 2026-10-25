package uk.ac.westminster.products_api;

/**
 * A PhysicalProduct IS-A Product because every physical product
 * is a type of product sold by the shop.
 *
 * A ShoppingCart HAS-A Product because a shopping cart contains products.
 */

public class PhysicalProduct extends Product {

    private double weightKg;
    private String dimensions;

    public PhysicalProduct() {}        // No-arg constructor

    // Full constructor
    public PhysicalProduct(long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}
