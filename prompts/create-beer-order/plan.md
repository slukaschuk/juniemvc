# Plan: Beer Order System Implementation

This plan outlines the steps to implement the Beer Order System based on the requirements defined in `requirements.md`, following the established project guidelines.

## Phase 1: Persistence Layer & Entities
1. **Implement `BaseEntity`**:
    - Create `guru.springframework.juniemvc.entities.BaseEntity` with common fields: `id`, `version`, `createdDate`, `updateDate`.
    - Use JPA annotations (`@MappedSuperclass`, `@Id`, `@Version`, `@CreationTimestamp`, `@UpdateTimestamp`).
2. **Refactor `Beer` Entity**:
    - Extend `BaseEntity`.
    - Add `@OneToMany` relationship to `BeerOrderLine`.
    - Apply Lombok `@ToString.Exclude` and `@EqualsAndHashCode.Exclude` to avoid circular dependencies.
3. **Create `BeerOrder` Entity**:
    - Extend `BaseEntity`.
    - Add fields: `customerRef`, `paymentAmount`, `status`.
    - Add `@OneToMany` relationship to `BeerOrderLine` with `cascade = CascadeType.ALL` and `orphanRemoval = true`.
    - Implement helper methods `addBeerOrderLine` and `removeBeerOrderLine`.
4. **Create `BeerOrderLine` Entity**:
    - Extend `BaseEntity`.
    - Add fields: `orderQuantity`, `quantityAllocated`, `status`.
    - Add `@ManyToOne` relationships to `BeerOrder` and `Beer`.
5. **Create Repositories**:
    - Create `BeerOrderRepository` and `BeerOrderLineRepository` in `guru.springframework.juniemvc.repositories` extending `JpaRepository`.

## Phase 2: DTOs and Mapping
1. **Create DTOs**:
    - Create `BeerOrderDto` and `BeerOrderLineDto` in `guru.springframework.juniemvc.models` as Java records or classes.
    - Add Jakarta Validation annotations (`@NotBlank`, `@NotNull`, `@Positive`).
2. **Implement Mappers**:
    - Create MapStruct mappers `BeerOrderMapper` and `BeerOrderLineMapper` in `guru.springframework.juniemvc.mappers`.
    - Configure mappers to ignore technical fields during DTO-to-Entity mapping for creation.

## Phase 3: Service Layer
1. **Define Service Interface**:
    - Create `BeerOrderService` with CRUD method signatures using DTOs.
2. **Implement Service**:
    - Create `BeerOrderServiceImpl` using **Constructor Injection**.
    - Define transaction boundaries: `@Transactional(readOnly = true)` for reads, `@Transactional` for writes.
    - Implement business logic for mapping between Entities and DTOs using the mappers.

## Phase 4: Web Layer
1. **Create Controller**:
    - Create `BeerOrderController` under `/api/v1/beer-orders`.
    - Use **package-private** visibility for class and methods.
    - Implement CRUD endpoints returning `ResponseEntity`.
    - Use `@Valid` for request body validation.

## Phase 5: Testing & Validation
1. **Persistence Testing**:
    - Create `BeerOrderRepositoryTest` using `@DataJpaTest` to verify entity relationships and CRUD.
2. **Service Testing**:
    - Create `BeerOrderServiceImplTest` using Mockito.
3. **Web Layer Testing**:
    - Create `BeerOrderControllerTest` using `@WebMvcTest`.
4. **Integration Testing**:
    - Create integration tests using `@SpringBootTest` with `RANDOM_PORT`.
    - Configure **Testcontainers** for a real database (MySQL/PostgreSQL) as per project standard.
5. **Guideline Verification**:
    - Ensure `spring.jpa.open-in-view=false` is set.
    - Verify constructor injection and package-private visibility where applicable.
