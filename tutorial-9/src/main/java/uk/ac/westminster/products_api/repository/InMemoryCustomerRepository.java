package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Address;
import uk.ac.westminster.products_api.Customer;

@Repository
public class InMemoryCustomerRepository implements CustomerRepository {

    // sample data, same result as before
    @Override
    public Customer findById(Long id) {
        Address address = new Address(
                "115 New Cavendish Street", "London", "W1W 6UW");
        return new Customer(id, "Ada Lovelace", "ada@example.com", address);
    }
}
