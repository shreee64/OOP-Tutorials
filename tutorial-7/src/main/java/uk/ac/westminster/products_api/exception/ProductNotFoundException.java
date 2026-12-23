package uk.ac.westminster.products_api.exception;

// unchecked, so nothing has to declare throws or catch it
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
