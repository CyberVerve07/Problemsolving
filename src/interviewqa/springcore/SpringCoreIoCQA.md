# Spring Core, IoC & Dependency Injection — Interview Q&A (Chapter 8: Q77–Q88)

Source: *Java Backend Developer — Short Answer Handbook*

---

### Q77. What is Spring Framework? Explain Inversion of Control (IoC) and Dependency Injection.

Spring is a Java framework for dependency management, web applications, transactions and data access. Inversion of Control means the framework manages object creation and lifecycle instead of application code controlling every dependency.

Dependency Injection supplies an object's collaborators, commonly through constructor injection. This reduces concrete coupling and makes components easier to test and replace.

---

### Q78. What is the Spring Inversion of Control (IoC) Container? Difference between `BeanFactory` and `ApplicationContext`?

The Inversion of Control (IoC) container creates, configures and manages Spring beans. It resolves dependencies, applies lifecycle callbacks and can create proxies for features such as transactions and asynchronous execution.

`BeanFactory` is the basic container interface. `ApplicationContext` builds on it with events, internationalization and convenient enterprise integration; it is the usual choice in Spring applications.

---

### Q79. Explain the complete Spring Bean lifecycle.

Spring reads bean definitions, instantiates a bean and injects its dependencies. It then performs aware callbacks and `BeanPostProcessor` callbacks before initialization, followed by initialization callbacks such as `@PostConstruct`.

Post-initialization processors may wrap the bean in a proxy. The container manages it until shutdown, when destruction callbacks such as `@PreDestroy` run for supported scopes.

---

### Q80. What are the different Bean scopes? What is the default scope?

Spring scopes include `singleton`, `prototype`, `request`, `session`, `application` and `websocket` in web-aware contexts. Singleton is the default and means one instance per bean definition per `ApplicationContext`.

Prototype creates a new instance when requested by the container, while web scopes follow a web lifecycle. Injecting a shorter-lived bean into a singleton may require a provider or scoped proxy.

---

### Q81. Are Spring Beans thread-safe by default? How would you make a singleton Bean thread-safe?

No. Singleton scope controls instance count; it does not make mutable fields thread-safe. A singleton service is commonly safe when it is stateless and keeps request-specific data in method-local variables.

If shared mutable state is required, I use immutable data, atomic types, concurrent collections or carefully scoped synchronization. I avoid storing user or request data in singleton fields.

---

### Q82. Explain `@Component`, `@Service`, `@Repository`, `@Controller` and `@Bean`.

`@Component` is a general stereotype discovered by component scanning. `@Service`, `@Repository` and `@Controller` are specialized stereotypes that communicate service, persistence and web-controller roles; `@Repository` can participate in exception translation.

`@Bean` is placed on a configuration method to register the returned object, useful for third-party classes or explicit construction. Stereotypes are class-level scanning markers; `@Bean` is method-based configuration.

---

### Q83. What is `@Autowired`? How does Spring resolve dependencies internally?

`@Autowired` asks Spring to inject a matching bean, typically by type. If multiple candidates exist, `@Qualifier`, `@Primary` or bean-name matching can help resolve ambiguity.

Constructor injection makes required dependencies explicit. Spring resolves candidates from the application context and may create proxies for beans requiring framework interception.

---

### Q84. What is `@ComponentScan`, and does Spring instantiate every class when the application starts?

`@ComponentScan` tells Spring which packages to inspect for component candidates. It does not make every class on the classpath a bean; candidates must match component/configuration rules.

Singleton beans are generally instantiated eagerly by default, while lazy beans are deferred. Prototype and scoped beans are created according to their scope and lookup lifecycle.

---

### Q85. What is the difference between `@Primary` and `@Qualifier`?

`@Primary` marks a preferred bean when multiple candidates match by type. It provides a default choice for injection points that do not specify a qualifier.

`@Qualifier` narrows candidates at a particular injection point, making the intended implementation explicit. I use qualifiers when a class needs a specific implementation regardless of the primary bean.

---

### Q86. What is lazy vs eager initialization? Explain `@Lazy`.

Eager initialization creates singleton beans during context startup, allowing many configuration problems to surface early. Lazy initialization defers creation until the bean is first requested.

`@Lazy` can move startup failures to runtime and should be used selectively for expensive optional components, not as a general fix for slow startup.

---

### Q87. What is circular dependency? How would you resolve circular dependencies between two or more services?

A circular dependency exists when bean A requires B while B also requires A, directly or through other beans. Constructor-injection cycles generally fail because neither object can be fully constructed first.

I resolve the design issue by extracting shared responsibilities, introducing an event/mediator or reversing an unnecessary dependency. Setter or lazy injection can sometimes break a cycle but should not hide poor boundaries.

---

### Q88. If you manually create `new EmployeeService()`, will Spring inject its `@Autowired EmployeeRepository`? If not, how can you inject a Spring-managed dependency into that instance?

No. An object created with `new` is not managed by Spring, so dependency injection, lifecycle callbacks and proxy-based features do not run for it.

Prefer obtaining `EmployeeService` from the `ApplicationContext` or injecting it into the caller. If manual construction is unavoidable, pass dependencies through its constructor explicitly.
