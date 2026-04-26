# Spring Test Module Submission

## Overview
This submission covers the Spring Test module topics:
- Testing with Spring Framework
- Spring Framework Testing Context
- Context caching
- Dirty context handling
- Integration testing with Spring Boot

## Questions and Answers

### 1. How can we configure the application context when running tests with `@SpringBootTest` annotation?
We can configure the application context in `@SpringBootTest` by using its attributes:
- `classes` to define which configuration classes should be loaded
- `properties` or `value` to provide inline properties directly in the test
- `args` to pass application arguments
- `webEnvironment` to control the web environment, such as `MOCK`, `RANDOM_PORT`, or `DEFINED_PORT`

Example:
```java
@SpringBootTest(
    classes = MyApplication.class,
    properties = {
        "app.message=hello",
        "feature.enabled=true"
    },
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class MyTest {
}
```

### 2. How can you exclude auto configuration from a test?
Auto-configuration can be excluded by:
- using `exclude` or `excludeName` on `@EnableAutoConfiguration`
- using the `spring.autoconfigure.exclude` property

Example:
```java
@SpringBootTest(properties = {
    "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"
})
class MyTest {
}
```

### 3. How many application contexts can be cached when running tests?
By default, Spring caches up to **32 application contexts**.

Spring uses a context cache to avoid rebuilding the application context for every test. When the maximum size is reached, Spring uses an **LRU (Least Recently Used)** eviction policy.

### 4. What are the side effects if we increase the cache size?
If we increase the cache size:
- more contexts remain available for reuse
- test execution may become faster for large test suites
- memory usage increases
- more resources stay open for longer

### 5. What would be the side effects if there was no caching?
If there was no caching:
- every test would rebuild the application context
- tests would run much more slowly
- resource usage would increase
- `@SpringBootTest` integration tests would become expensive and inefficient

### 6. Can `@MockBean` be used if the bean is not already defined in the application context?
Yes. `@MockBean` can replace an existing bean, but if the bean does not already exist, Spring Boot adds a new mock bean to the application context.

## Dirty Context Concept
Sometimes one test changes the state of the application context in a way that affects another test. This can cause tests to pass when run individually but fail when run together.

To solve this, Spring provides `@DirtiesContext`, which tells Spring that the context is no longer clean and should be rebuilt before the next test.

## Exercise Summary

### 1. Dirty Context Example
A simple test case can demonstrate dirty context by modifying shared bean state in one test and observing incorrect behavior in another test when the context is reused.

Implemented tests:
- `DirtyContextLeakingStateTest` shows state leaking from one test method to the next when the context is reused
- `DirtyContextFixedTest` uses `@DirtiesContext` so the second test gets a fresh application context

### 2. Insert Properties Without a `.properties` File
This can be done directly inside the test using:
```java
@SpringBootTest(properties = {
    "custom.value=test-data"
})
```

Implemented test:
- `InlinePropertiesIntegrationTest` sets `app.greeting.prefix=Welcome` directly in the annotation and verifies the endpoint response

### 3. Integration Tests
Integration tests should verify that the main parts of the application work together correctly, including:
- loading the full Spring context
- calling service methods
- testing repository behavior
- testing controller endpoints if applicable

Implemented tests:
- `GreetingServiceIntegrationTest` verifies that the Spring context loads and wires the service correctly
- `InlinePropertiesIntegrationTest` starts the web server on a random port and calls the real HTTP endpoint

## Conclusion
This module helped build understanding of Spring testing, context management, dirty contexts, caching, mocking with `@MockBean`, and integration testing using `@SpringBootTest`.
