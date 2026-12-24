package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Customer;

public interface CustomerRepository {
    Customer findById(Long id);
}
