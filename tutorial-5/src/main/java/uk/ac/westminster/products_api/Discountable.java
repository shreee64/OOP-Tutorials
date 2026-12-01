package uk.ac.westminster.products_api;

// just a contract, no bodies and no fields
public interface Discountable {
    void applyDiscount(double rate);
    double getDiscountedPrice();
}
