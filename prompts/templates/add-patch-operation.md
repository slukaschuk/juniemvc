# Prompt Variables
Apply the following variables to placeholders in the prompt. Placeholders are denoted by `${variable}` syntax.

# Placeholder Definitions
* entity_name = `EntityName`
* controller_name = `ControllerName`
* dto_name = `DTOName`
* mapper_name = `MapperName`

## Task Description
Your task is to add PATCH update support for the existing `${entity_name}` resource.
PATCH operations must allow updating one or more properties while leaving all omitted or `null` properties unchanged. 
Do not overwrite existing entity values with `null`.
Use guidelines from the file `.junie/guidelines.md`.

## Task Steps
* Inspect the existing entity `${entity_name}`, controller `${controller_name}`, service, mapper `${mapper_name}`, DTOs, repository, and tests.
* Add a new PATCH endpoint to the existing controller for updating an existing `${entity_name}` by id.
* Use the existing API path conventions. Do not create a new unrelated controller or resource path.
* Create a new DTO named `${dto_name}` for the PATCH request.
* The PATCH request DTO must include only properties that are allowed to be partially updated.
* Do not add `@NotNull`, `@NotBlank`, or other required-field validation constraints to the PATCH DTO.
* Keep field-level validation only where it is valid for optional values, for example, format, size, min, or max constraints if already used by the project.
* Add or update the service layer method to support partial update by id.
* The service method should load the existing `${entity_name}` entity from the repository.
* If the entity is not found, follow the existing project convention for not-found handling.
* Add a MapStruct mapper update method that copies values from `${dto_name}` into the existing `${entity_name}` entity.
* Configure the MapStruct update method to ignore `null` properties so omitted or `null` request fields do not overwrite existing values.
* Use `@MappingTarget` for updating the existing entity instance.
* Use MapStruct null handling, for example `nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE`, following the existing project conventions.
* Save the updated entity using the existing repository pattern if required by the project.
* Return the updated response DTO using the existing response mapping conventions.
* Update OpenAPI documentation to include the PATCH operation and the new PATCH request schema.
* Ensure the OpenAPI documentation clearly shows that PATCH request properties are optional.
* Update existing controller, service, mapper, and repository tests affected by the new PATCH operation.
* Add tests to verify that a single property can be updated while other properties remain unchanged.
* Add tests to verify that multiple properties can be updated in one PATCH request.
* Add tests to verify that `null` properties in the PATCH request do not overwrite existing entity values.
* Add tests to verify not-found behavior when patching a non-existing `${entity_name}`.
* Verify that all tests are passing.
* Review the implementation against `.junie/guidelines.md` and preserve existing project style.

## Additional Requirements
* Do not change existing POST or PUT behavior.
* Do not make PATCH behave like a full replacement.
* Do not add database migrations unless the PATCH operation requires a new persistent property.
* Do not refactor unrelated code.
* Do not expose the entity directly from the controller.
* Preserve existing DTO, mapper, package, naming, and exception-handling conventions.