# Prompt Variables
Apply the following variables to placeholders in the prompt. Placeholders are denoted by `${variable}` syntax.

# Placeholder Definitions
The following key-value pairs are used to replace placeholders in the prompt. Format variable defines the variable name, 
and value defines the value to replace the placeholder with.

* entity_name = `FooEntity`
* property_name = `propertyName`
* property_type = `String`

## Task Description
Your task is to add a new property `${property_name}` of type `${property_type}` to the existing entity `${entity_name}` 
and update all related application layers accordingly.

The implementation must include the database migration, entity update, DTO update, API documentation update, 
and test verification. Use guidelines from the file `.junie/guidelines.md`.

## Task Steps
* Inspect the existing entity `${entity_name}` and identify the database table mapped to this entity.
* Create a new Flyway migration script to add the new column for `${property_name}` to the corresponding database table.
* The database column type should match the Java property type `${property_type}` according to the existing project conventions.
* Add the new property `${property_name}` of type `${property_type}` to the existing entity `${entity_name}`.
* Update the relevant request and response DTOs to include `${property_name}` where appropriate.
* Update any mapper or conversion logic between the entity and DTOs to include `${property_name}`.
* Update service-layer logic if required so the new property is correctly saved, updated, and returned.
* Do not create a new entity, controller, API path, or unrelated business operation.
* Preserve existing behavior and avoid changing unrelated code.
* Update the OpenAPI documentation to include the new property in the relevant request and response schemas.
* Update existing unit and integration tests affected by the new property.
* Add new tests where required to verify that `${property_name}` is persisted, mapped, and returned correctly.
* Verify that all updated tests are passing.
* Review the implementation against `.junie/guidelines.md` and ensure the generated code follows the project conventions.

## Additional Requirements
* Follow the existing naming, package, validation, and mapping conventions in the project.
* Do not introduce unnecessary abstractions or refactor unrelated code.
* If the property requires validation, apply the appropriate Jakarta Validation annotations based on the existing DTO patterns.
* If the property is optional, make the database column nullable unless existing requirements indicate otherwise.
* If the property is required, update validation rules and the Flyway migration accordingly.