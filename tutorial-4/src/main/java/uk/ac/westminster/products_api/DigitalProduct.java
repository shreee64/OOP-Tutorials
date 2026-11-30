package uk.ac.westminster.products_api;

// a DigitalProduct IS-A Product because it is still something we sell, it just gets downloaded
public class DigitalProduct extends Product {
    private String downloadUrl;
    private double fileSizeMB;

    // jackson needs this empty one
    public DigitalProduct() {
    }

    public DigitalProduct(Long id, String name, double price,
                          String downloadUrl, double fileSizeMB) {
        super(id, name, price); // has to be the first line
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }
}
