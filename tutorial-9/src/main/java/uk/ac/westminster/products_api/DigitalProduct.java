package uk.ac.westminster.products_api;

// a DigitalProduct IS-A Product because it is still something we sell, it just gets downloaded
public class DigitalProduct extends Product implements Discountable {
    private String downloadUrl;
    private double fileSizeMB;
    private double discountedPrice;

    // jackson needs this empty one
    public DigitalProduct() {
    }

    public DigitalProduct(Long id, String name, double price,
                          String downloadUrl, double fileSizeMB) {
        super(id, name, price); // has to be the first line
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
        this.discountedPrice = price;
    }

    @Override
    public String getSummary() {
        return "Digital: " + getName() + " | Download: " + downloadUrl;
    }

    @Override
    public void applyDiscount(double rate) {
        // discount rule: only 0 to 20% is allowed
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        // nothing is shipped so the full rate applies
        this.discountedPrice = getPrice() * (1 - rate);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public String getDownloadUrl() { return downloadUrl; }
    public double getFileSizeMB() { return fileSizeMB; }
}
