package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository(); // fresh for every test
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldKeepIdWhenSavingProductThatAlreadyHasOne() {
        Product update = new DigitalProduct(50L, "Old notes", 2.99, "/dl/3", 0.5);

        Product saved = repository.save(update);

        assertEquals(50L, saved.getId());
        assertTrue(repository.findById(50L).isPresent());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.findById(999L).isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product notes = repository.save(
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1));

        repository.delete(notes.getId());

        assertTrue(repository.findById(notes.getId()).isEmpty());
    }

    @Test
    void shouldReturnCopyOfStoredProducts() {
        int before = repository.findAll().size();

        repository.findAll().clear(); // only clears the copy

        assertEquals(before, repository.findAll().size());
    }
}
