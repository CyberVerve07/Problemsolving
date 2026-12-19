# Spring Boot, REST API & Exception Handling — Interview Q&A (Chapter 9: Q89–Q98)

Source: *Java Backend Developer — Short Answer Handbook*

---

### Q89. What is the difference between Spring and Spring Boot? Explain Spring Boot auto-configuration.

Spring provides the core framework and modules for dependency injection, web applications and data access. Spring Boot adds opinionated defaults, starter dependencies, embedded servers and production-oriented features.

Auto-configuration uses the classpath, existing beans and configuration properties to create likely-needed beans conditionally. It backs off when the application supplies its own configuration.

---

### Q90. What is `@SpringBootApplication`? Explain its three major annotations.

`@SpringBootApplication` combines `@SpringBootConfiguration`, `@EnableAutoConfiguration` and `@ComponentScan`. It marks a primary configuration class, enables conditional Boot configuration and scans the package containing the class and its subpackages.

Placing the main application class in a suitable root package helps Spring discover application components consistently.

---

### Q91. What is the difference between `@Configuration` and `@Component`?

`@Component` marks a class as a component candidate for scanning. `@Configuration` is a specialized configuration component intended to declare bean definitions through `@Bean` methods.

A full `@Configuration` class is enhanced by Spring so calls between `@Bean` methods respect container-managed singleton semantics. Lite configuration does not provide the same method interception.

---

### Q92. What is the difference between `application.properties`, `application.yml` and Spring Profiles?

Properties and YAML both configure Spring Boot; YAML supports nested structure and can be easier to read for hierarchical settings. They are alternative formats, not different configuration engines.

Profiles allow environment-specific settings such as `dev`, `test` and `prod`. I keep secrets outside source control and use environment variables or a secret manager for sensitive values.

---

### Q93. Explain the complete Spring MVC request lifecycle and the role of `DispatcherServlet`.

The servlet container receives the Hypertext Transfer Protocol (HTTP) request and routes it to Spring's `DispatcherServlet`. It consults `HandlerMappings`, selects a controller method and uses a `HandlerAdapter` to invoke it.

The controller delegates to services; message converters or a view resolver process the return value. Exception resolvers handle failures, and the servlet writes the response with status and headers.

---

### Q94. What is the difference between `@Controller` and `@RestController`?

`@Controller` marks an MVC controller where methods commonly return view names or model data for rendering. `@ResponseBody` can be added to return response content directly.

`@RestController` combines `@Controller` and `@ResponseBody`, so method return values are written to the Hypertext Transfer Protocol (HTTP) response through message converters, commonly as JavaScript Object Notation (JSON).

---

### Q95. How do you implement a Representational State Transfer (REST) API with validation, pagination and sorting?

I define a request Data Transfer Object (DTO) with validation annotations such as `@NotNull`, `@Size` and `@Positive`, then use `@Valid` at the controller boundary. The service independently enforces business rules.

For large result sets, I accept `Pageable` or explicit `page`/`size`/`sort` parameters, validate allowed sort fields and return records with paging metadata. Stable ordering and database indexes are important.

---

### Q96. What is the difference between `PUT` and `PATCH`? Explain HTTP status codes `200`, `201`, `204`, `400`, `401`, `403`, `404` and `500`.

`PUT` generally replaces a resource representation and is intended to be idempotent; `PATCH` applies a partial modification, with idempotence depending on patch semantics. `200` means success with a representation, `201` created and `204` success with no response body.

`400` is bad request, `401` means authentication is required or invalid, `403` means access is forbidden, `404` means not found and `500` indicates unexpected server failure. I keep status codes consistent with the Application Programming Interface (API) contract.

---

### Q97. How do you implement global exception handling using `@ControllerAdvice` and `@ExceptionHandler`?

`@ControllerAdvice` provides cross-controller exception handling. Methods annotated with `@ExceptionHandler` map exception types to response bodies and Hypertext Transfer Protocol (HTTP) statuses, keeping controllers focused on request handling.

I return a consistent error schema with stable error code, safe message, timestamp and correlation ID. I never expose stack traces or sensitive internal details to clients.

---

### Q98. How do you upload and process a file through a Spring Boot REST endpoint?

I expose a multipart endpoint using `MultipartFile`, validate size, content type and file signature, and generate a safe server-side name rather than trusting the client filename. I enforce authorization and storage limits.

For large files, I stream to durable storage and process asynchronously instead of loading everything into heap. I track processing status and clean up failed or abandoned uploads.
