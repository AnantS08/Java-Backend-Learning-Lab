# Java Backend Learning Lab

An interactive, multi-module Java and Spring Boot showcase built from first principles. Rather than scattering exercises across disconnected scripts, every concept learned—from basic syntax and memory management to concurrency, JPA persistence, and REST APIs—is implemented as reusable, tested modules exposed through a single interactive web interface.

## Architecture & Vision

Each module encapsulates a specific layer of the Java backend stack. Core logic is decoupled from I/O so every implementation can be executed via CLI runners during initial study and later invoked directly by a web layer.

- **Read-Only Code Showcase:** Displays the actual `.java` source files, architectural notes, and trade-offs for each topic.
- **Interactive Sandboxes:** Allows users to pass live inputs into underlying Java implementations (e.g., testing operators, running data structure operations, triggering file exports, or hitting REST endpoints) and inspect real-time outputs without modifying source files.

## Module Roadmap

- [x] **`java-core`** — Syntax, `print`/`println`, operators, control flow, OOP, collections, exception handling, and File I/O.
- [ ] **`java-advanced`** — Generics, streams, lambdas, multithreading, `CompletableFuture`, and JVM memory/GC behavior.
- [ ] **`database`** — JDBC fundamentals, connection pooling, Hibernate ORM, Spring Data JPA, and `@Transactional` boundaries.
- [ ] **`spring-boot`** — Dependency injection, RESTful APIs, validation, Spring Security, and batch processing.
- [ ] **`web-app`** — Read-only source viewer and interactive UI connecting all underlying modules.

## Tech Stack

- **Language:** Java 17
- **Build Tool:** Apache Maven (Multi-Module)
- **Frameworks (Upcoming):** Spring Boot, Spring Data JPA, Spring Security