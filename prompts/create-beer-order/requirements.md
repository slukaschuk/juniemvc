# Requirements: Beer Order System Implementation

## Overview
Implement a Beer Order System that allows customers to place orders for beers. This involves creating new entities, repositories, services, and REST controllers, while adhering to the project's Spring Boot guidelines.

## 1. JPA Entity Implementation

### 1.1 Base Entity
Modify or ensure the existence of a `BaseEntity` in `guru.springframework.juniemvc.entities` to reduce boilerplate. All entities should extend this class.

```java
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Version
    private Integer version;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdDate;

    @UpdateTimestamp
    private LocalDateTime updateDate;
}
```

### 1.2 Beer Entity (Update)
Update the existing `Beer` entity to include a bidirectional relationship with `BeerOrderLine`.

*   **Relationship**: `@OneToMany` with `BeerOrderLine`.
*   **Lombok**: Use `@ToString.Exclude` and `@EqualsAndHashCode.Exclude` on the collection to prevent circular dependencies.

### 1.3 BeerOrder Entity
Create a `BeerOrder` entity representing a customer order.

*   **Fields**: `customerRef` (String), `paymentAmount` (BigDecimal), `status` (String).
*   **Relationship**: `@OneToMany` with `BeerOrderLine` (mappedBy = "beerOrder", cascade = CascadeType.ALL, orphanRemoval = true).
*   **Helper Methods**: Implement `addBeerOrderLine(BeerOrderLine line)` and `removeBeerOrderLine(BeerOrderLine line)` to manage the bidirectional relationship correctly.

### 1.4 BeerOrderLine Entity
Create a `BeerOrderLine` entity to represent items within an order.

*   **Fields**: `orderQuantity` (Integer), `quantityAllocated` (Integer), `status` (String).
*   **Relationships**:
    *   `@ManyToOne` with `BeerOrder` (owning side).
    *   `@ManyToOne` with `Beer` (owning side).

## 2. Data Access Layer (Repositories)
Create repositories extending `JpaRepository` for the new entities in `guru.springframework.juniemvc.repositories`:

*   `BeerOrderRepository`
*   `BeerOrderLineRepository`

## 3. Data Transfer Objects (DTOs) & Mappers
Follow Guideline 6 (Separate Web Layer from Persistence Layer) and Guideline 8 (Use Command Objects).

### 3.1 DTOs
Create `BeerOrderDto` and `BeerOrderLineDto` in `guru.springframework.juniemvc.models`.
*   Use Java `record` if possible, or classes consistent with `BeerDto`.
*   Include Jakarta Validation annotations (e.g., `@NotBlank`, `@NotNull`, `@Positive`).

### 3.2 Mappers
Create MapStruct mappers in `guru.springframework.juniemvc.mappers`:

*   `BeerOrderMapper`: Map between `BeerOrder` and `BeerOrderDto`.
*   `BeerOrderLineMapper`: Map between `BeerOrderLine` and `BeerOrderLineDto`.
*   Ensure mappers ignore technical fields (id, version, timestamps) when mapping from DTO to Entity for creation.

## 4. Service Layer
Implement business logic in `guru.springframework.juniemvc.services`.

*   **Interface**: `BeerOrderService` defining CRUD operations.
*   **Implementation**: `BeerOrderServiceImpl`.
*   **Requirements**:
    *   Use **Constructor Injection** (Guideline 1).
    *   Define **Transaction Boundaries** (Guideline 4):
        *   `@Transactional(readOnly = true)` for search/list methods.
        *   `@Transactional` for create, update, and delete methods.
    *   Methods should accept/return DTOs, not entities.

## 5. Web Layer (Controllers)
Create REST controllers in `guru.springframework.juniemvc.controllers`.

*   **Endpoint**: `/api/v1/beer-orders` (Guideline 7).
*   **Visibility**: Use **package-private** for classes and methods (Guideline 2).
*   **Implementation**:
    *   Use `ResponseEntity<T>` to return appropriate HTTP status codes (200 OK, 201 Created, 204 No Content, 404 Not Found).
    *   Support CRUD: `GET` (all), `GET` (by id), `POST` (create), `PUT` (update), `DELETE`.
    *   Use `@Valid` on request bodies.

## 6. Testing Requirements

### 6.1 Repository Tests
*   Create `BeerOrderRepositoryTest` using `@DataJpaTest`.
*   Verify basic CRUD operations and relationship persistence.

### 6.2 Service Tests
*   Create `BeerOrderServiceImplTest` using Mockito to mock dependencies.
*   Verify business logic and interactions with repositories/mappers.

### 6.3 Controller Tests (Integration)
*   Create `BeerOrderControllerTest` using `@WebMvcTest` for unit testing the web layer.
*   Create integration tests using `@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)` (Guideline 13).
*   Use **Testcontainers** for a real database during integration tests (Guideline 12).

## 7. Additional Constraints
*   **OSIV**: Ensure `spring.jpa.open-in-view=false` is set in `application.properties` (Guideline 5).
*   **Lombok**: Use `@Builder` and proper constructor annotations on all new entities and DTOs.
*   **Logging**: Use SLF4J for logging. Never use `System.out.println()`.
