# Spring Boot Interview Q&A Guide

## Table of Contents
1. [Spring Boot Basics](#spring-boot-basics)
2. [Spring Boot Intermediate](#spring-boot-intermediate)
3. [Dependency Injection & Request Mapping](#dependency-injection--request-mapping)
4. [Advanced Spring Boot](#advanced-spring-boot)

---

## Spring Boot Basics

### What is Spring Boot?
**Answer:**
Spring Boot is a framework that simplifies Spring application setup by providing default configurations, embedded servers, and starter dependencies. It reduces boilerplate and enables rapid development.

**Example:**
```java
@SpringBootApplication
public class MyApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```
**Key takeaway:** Simplifies Spring development with convention over configuration.

---
### Advantages of Spring Boot
- Embedded server support
- Starter dependencies
- Auto-configuration
- Reduced boilerplate
- Easy production-ready features (metrics, monitoring)

**Example:** Adding `spring-boot-starter-data-jpa` automatically configures JPA and DataSource.

**Key takeaway:** Speeds up development and reduces manual setup.

---
### @SpringBootApplication Annotation
- Combines `@Configuration`, `@EnableAutoConfiguration`, `@ComponentScan`
- Marks the main class for Spring Boot.

---
### @Component, @Service, @Repository
- **@Component:** Generic Spring bean.
- **@Service:** Service layer bean.
- **@Repository:** DAO layer bean with exception translation.

---
### Dependency Injection & @Autowired
- DI injects dependencies rather than creating objects manually.
- `@Autowired` injects beans automatically.

**Example:**
```java
@Autowired
private UserService userService;
```

---
### Spring Boot Starters
- Predefined dependencies for specific features (e.g., `spring-boot-starter-web`).

---
### application.properties File
- Stores configuration like database URL, port, logging levels.

---
### Spring vs Spring Boot
| Spring | Spring Boot |
|-------|------------|
| Requires manual setup | Auto-configuration |
| Needs WAR deployment | Embedded server |

---
### IOC Container in Spring
- Manages bean creation, injection, and lifecycle.

---

## Spring Boot Intermediate

### Auto-configuration
Automatically configures beans based on classpath and properties.

### @Configuration and @Bean
- `@Configuration`: marks config class.
- `@Bean`: declares beans.

### Profiles (@Profile)
- Define environment-specific beans.
- Activate via `spring.profiles.active=dev`

### @Transactional
- Manages database transactions with rollback support.

### Global Exception Handler
- Use `@ControllerAdvice` + `@ExceptionHandler`

### application.properties vs application.yml
- Properties: key-value, flat.
- YAML: hierarchical, better for nested config.

### CommandLineRunner & ApplicationRunner
- Execute code after app startup.

### Embedded Server (Tomcat)
- Spring Boot includes Tomcat by default; no external deployment needed.

### Overriding Auto-configurations
- Define custom beans with `@Primary` or exclude via `@EnableAutoConfiguration(exclude = ...)`

### Circular Dependencies
- Use `@Lazy` injection or redesign dependencies.

---

## Dependency Injection & Request Mapping

### Constructor vs Field vs Setter Injection
- Constructor: preferred, immutable.
- Field: less verbose.
- Setter: optional dependencies.

### @Qualifier and @Primary
- `@Qualifier`: select specific bean.
- `@Primary`: default bean.
- `@Qualifier` overrides `@Primary`.

### Request Mapping Annotations
- `@GetMapping` shorthand for `@RequestMapping(method=GET)`
- `@PathVariable` vs `@RequestParam`
- POST = create, PUT = full update, PATCH = partial update

### Exception Handling
- `@ExceptionHandler` for single controller
- `@ControllerAdvice` for global handling

### Other Annotations
- `@ComponentScan` scans packages
- `@EnableAutoConfiguration` auto-configures beans
- `@Async` for async tasks
- `@Scheduled` for periodic execution
- `@Cacheable` caches results
- `@CacheEvict` removes cached data

---

## Advanced Spring Boot

### Bean Lifecycle & Hooks
- Phases: instantiation → DI → post-processing → init → destroy
- Use `@PostConstruct` and `@PreDestroy`

### Proxies (JDK vs CGLIB)
- JDK: interface-based
- CGLIB: class-based
- Enables AOP, transactions, caching

### @Autowired, @Inject, @Resource Differences
- `@Autowired`: Spring-specific
- `@Inject`: Java standard
- `@Resource`: JSR-250, uses name

### Inject Prototype into Singleton
- Use `ObjectProvider` or `@Lookup`

### Bean Scopes
- Singleton (default)
- Prototype
- Request
- Session
- Application

### Custom Auto-configuration
- Conditional beans with `@ConditionalOnClass`, `@ConditionalOnMissingBean`

### Spring Boot Actuator & Endpoints
- `/actuator/health`, `/metrics`, `/env`, `/loggers`

### Custom Health Checks
- Implement `HealthIndicator`

### Conditional Annotations
- `@ConditionalOnProperty`, `@ConditionalOnClass` control bean creation

### Custom Metrics & Monitoring
- Use `MeterRegistry` to record business metrics

---

**Key takeaway:**
Spring Boot simplifies development, auto-configures common patterns, and supports advanced monitoring and flexible DI with scopes, proxies, and conditional configurations.

---

*End of Guide*

