# Task List: Beer Order System Implementation

## Phase 1: Persistence Layer & Entities
- [x] Implement `BaseEntity` in `guru.springframework.juniemvc.entities.BaseEntity` with fields: `id`, `version`, `createdDate`, `updateDate`.
- [x] Refactor `Beer` entity to extend `BaseEntity`.
- [x] Add `@OneToMany` relationship to `BeerOrderLine` in `Beer` entity.
- [x] Add `@ToString.Exclude` and `@EqualsAndHashCode.Exclude` to `Beer` entity relationships.
- [x] Create `BeerOrder` entity extending `BaseEntity` with fields: `customerRef`, `paymentAmount`, `status`.
- [x] Add `@OneToMany` relationship to `BeerOrderLine` in `BeerOrder` with cascade and orphan removal.
- [x] Implement helper methods `addBeerOrderLine` and `removeBeerOrderLine` in `BeerOrder`.
- [x] Create `BeerOrderLine` entity extending `BaseEntity` with fields: `orderQuantity`, `quantityAllocated`, `status`.
- [x] Add `@ManyToOne` relationships to `BeerOrder` and `Beer` in `BeerOrderLine`.
- [x] Create `BeerOrderRepository` interface in `guru.springframework.juniemvc.repositories`.
- [x] Create `BeerOrderLineRepository` interface in `guru.springframework.juniemvc.repositories`.

## Phase 2: DTOs and Mapping
- [x] Create `BeerOrderDto` record/class in `guru.springframework.juniemvc.models` with validation annotations.
- [x] Create `BeerOrderLineDto` record/class in `guru.springframework.juniemvc.models` with validation annotations.
- [x] Create `BeerOrderMapper` MapStruct interface in `guru.springframework.juniemvc.mappers`.
- [x] Create `BeerOrderLineMapper` MapStruct interface in `guru.springframework.juniemvc.mappers`.

## Phase 3: Service Layer
- [x] Create `BeerOrderService` interface with CRUD method signatures.
- [x] Implement `BeerOrderServiceImpl` using constructor injection and `@Service`.
- [x] Apply `@Transactional(readOnly = true)` to query methods in `BeerOrderServiceImpl`.
- [x] Apply `@Transactional` to data-modifying methods in `BeerOrderServiceImpl`.

## Phase 4: Web Layer
- [x] Create `BeerOrderController` with package-private visibility.
- [x] Implement REST endpoints for `BeerOrder` CRUD under `/api/v1/beer-orders`.
- [x] Use `ResponseEntity` for all controller responses.
- [x] Use `@Valid` for request body validation in controller methods.

## Phase 5: Testing & Validation
- [x] Create `BeerOrderRepositoryTest` using `@DataJpaTest`.
- [x] Create `BeerOrderServiceImplTest` using Mockito.
- [x] Create `BeerOrderControllerTest` using `@WebMvcTest`.
- [x] Create Integration Tests using `@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)`.
- [x] Configure and use Testcontainers for integration tests.
- [x] Verify `spring.jpa.open-in-view=false` is set in `application.properties`.
- [x] Perform a final audit to ensure all Spring Boot guidelines are followed (Constructor injection, package-private visibility, etc.).
