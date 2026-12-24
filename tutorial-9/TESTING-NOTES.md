# Testing notes

What I tested: DigitalProductTest covers the price rule (no negative price, zero allowed) and the discount rule at both boundaries (0 and 0.20 accepted, -0.01 and 0.21 rejected), ProductServiceTest covers every ProductService method with a success and a failure case where one exists, and InMemoryProductRepositoryTest covers save, findById, delete and the copy that findAll returns.

Why the repository is mocked: in ProductServiceTest the ProductRepository is a Mockito mock, so the real storage never runs and when one of those tests fails the problem is in a business rule in ProductService, not in storage.

What coverage showed: InMemoryProductRepository was mostly red until I wrote InMemoryProductRepositoryTest because the service tests only use a mock of it, and ProductController, CustomerController and HelloController still have no tests at all.
