# Architecture notes

## Layer audit
- A: Pass. No controller references a repository.
- B: Pass. No service uses HTTP classes.
- C: Fixed. CustomerController built the customer itself. It now calls CustomerService, which uses CustomerRepository.
- D: Pass. ProductService throws ProductNotFoundException and GlobalExceptionHandler turns it into 404.
- E: Pass. Services depend on repository interfaces.
- F: Pass. Application classes use constructor injection.
- G: Pass. Controllers, services and the exception handler keep no per-request data in fields.

## Architecture rationale

### 1. Architecture
The application uses three layers. ProductController handles HTTP requests, ProductService holds product operations such as searching and deleting, and InMemoryProductRepository stores products behind the ProductRepository interface. Customers follow the same structure through CustomerController, CustomerService and CustomerRepository.

### 2. Quality
ProductService depends on the ProductRepository interface rather than a concrete class, so coupling between business logic and storage is low. Each layer has one kind of job, which gives high cohesion and makes changes easier to locate.

### 3. Evidence
ProductServiceTest replaces the repository with a Mockito mock, so the service is tested without real storage. ProductControllerTest checks the 201, 204 and 404 responses. The sequence diagram in docs/diagrams/post-sequence.md shows one request passing through each layer, and the layer audit above records the structural checks.

### 4. Trade-off
Storage is in memory, which keeps the project simple and focused on object-oriented design. The cost is that changes are lost on restart and separate instances cannot share data. Moving to a database would need a new ProductRepository implementation and configuration, while ProductService could keep the same interface.

## Coursework self-audit
| LO | Evidence | Status |
|----|----------|--------|
| LO1 | Product, DigitalProduct, PhysicalProduct, Discountable | Done |
| LO2 | ProductController, GlobalExceptionHandler | Done |
| LO3 | Layer audit, repository interfaces, src/test | Done |
| LO4 | Rationale, TESTING-NOTES.md; sustainability and ethics (Lecture 10) | Missing |
| LO5 | Diagrams, Git history; Swagger screenshots and AI-use notes | Missing |

## Still to do
- Take two Swagger screenshots (by 27 December 2026)
- Export both diagrams as PNG and write AI-use notes (by 28 December 2026)
- Add sustainability and ethics points (by 30 December 2026)
