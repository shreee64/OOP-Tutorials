package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;

import java.util.List;
import java.util.Optional;

// a contract, no annotation, no bodies, no fields
// it says WHAT storage has to do, never HOW
public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product save(Product product);
    void delete(Long id);
}
