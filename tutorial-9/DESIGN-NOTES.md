# Design notes

Modularity: I applied dependency inversion in ProductService.java, which only knows the ProductRepository interface and never InMemoryProductRepository, so the storage is separate from the business rules.

Testability: ProductService and ProductController now take their dependencies through their constructors, so in a test I can write new ProductService(fakeRepository) with a fake repository, which I couldn't do in Tutorial 5 when the controller had a private @Autowired field.

The swap test: if I moved to a database I would only add a new class that implements ProductRepository and change which one Spring picks, and ProductService.java and ProductController.java would not change at all.
