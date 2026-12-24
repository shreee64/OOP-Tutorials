```mermaid
classDiagram
  class Product {
    <<abstract>>
    -Long id
    -String name
    -double price
    +getSummary()* String
    +setPrice(double price) void
  }
  class DigitalProduct {
    -String downloadUrl
    -double fileSizeMB
    -double discountedPrice
  }
  class PhysicalProduct {
    -double weightKg
    -String dimensions
    -double discountedPrice
  }
  class Discountable {
    <<interface>>
    +applyDiscount(double rate) void
    +getDiscountedPrice() double
  }
  class ProductRepository {
    <<interface>>
    +findAll() List~Product~
    +findById(Long id) Optional~Product~
    +save(Product product) Product
    +delete(Long id) void
  }
  class InMemoryProductRepository {
    <<Repository>>
    -Map store
    -Long nextId
  }
  class ProductService {
    <<Service>>
    -ProductRepository repository
    +findAll() List~Product~
    +findById(Long id) Product
    +addProduct(Product product) Product
    +deleteProduct(Long id) void
    +findByName(String name) List~Product~
    +getAllSummaries() List~String~
  }
  class ProductController {
    <<RestController>>
    -ProductService productService
    +getAllProducts() List~Product~
    +getSummaries() List~String~
    +search(String name) List~Product~
    +getProductById(Long id) Product
    +addProduct(DigitalProduct product) Product
    +deleteProduct(Long id) void
  }
  class CustomerController {
    <<RestController>>
    -CustomerService customerService
    +getById(Long id) Customer
  }
  class CustomerService {
    <<Service>>
    -CustomerRepository repository
    +findById(Long id) Customer
  }
  class CustomerRepository {
    <<interface>>
    +findById(Long id) Customer
  }
  class InMemoryCustomerRepository {
    <<Repository>>
  }
  class Customer {
    -Long id
    -String name
    -String email
    -Address address
  }
  class Address {
    -String street
    -String city
    -String postcode
  }
  class Person {
    -String name
    -String email
  }
  class HelloController {
    <<RestController>>
    +hello() String
    +status() String
    +goodbye() String
  }
  class GlobalExceptionHandler {
    <<ControllerAdvice>>
    +handleNotFound(ProductNotFoundException ex) ResponseEntity~ErrorResponse~
  }
  class ErrorResponse {
    -String message
    -int status
    -LocalDateTime timestamp
  }
  Product <|-- DigitalProduct
  Product <|-- PhysicalProduct
  Discountable <|.. DigitalProduct
  Discountable <|.. PhysicalProduct
  ProductRepository <|.. InMemoryProductRepository
  CustomerRepository <|.. InMemoryCustomerRepository
  RuntimeException <|-- ProductNotFoundException
  ProductController --> ProductService
  ProductService --> ProductRepository
  CustomerController --> CustomerService
  CustomerService --> CustomerRepository
  Customer --> Address
  InMemoryProductRepository --> Product
  ProductService ..> ProductNotFoundException : throws
  GlobalExceptionHandler ..> ProductNotFoundException : handles
  GlobalExceptionHandler ..> ErrorResponse : creates
```
