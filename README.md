# Java Demo Project

**Explore. Build. Test. Java.**

A practical, open-source Java demonstration and reference repository for developers, students, IDE makers, editor developers, compiler and language-server authors, and anyone who wants to verify Java language support in a development environment.

Use this project to learn Java by example or clone it to test Java syntax highlighting, code completion, diagnostics, navigation, refactoring, Maven integration, debugging, and automated test support.

[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)](https://openjdk.org/projects/jdk/21/)
[![Maven](https://img.shields.io/badge/Build-Maven-blue?logo=apachemaven)](https://maven.apache.org/)
[![Tests](https://img.shields.io/badge/Tests-JUnit%205-green?logo=junit5)](https://junit.org/junit5/)

## Project information

- **Project:** Java Demo Project
- **Repository name:** `java-demo-project`
- **Author and maintainer:** **Samiya Khan**
- **GitHub profile:** [@samiyakhandev-sudo](https://github.com/samiyakhandev-sudo)
- **Contact:** [info.gktalk@gmail.com](mailto:info.gktalk@gmail.com)
- **Primary purpose:** Java language demonstrations and IDE / editor compatibility testing
- **Java version:** JDK 21
- **Build tool:** Apache Maven
- **Test framework:** JUnit 5

This project is intended to be useful as a general Java reference repository for developers, students, IDE makers, editor developers, compiler authors, and language-server developers. The GitHub repository owner may be selected independently; the author and maintainer attribution remains **Samiya Khan**.

## Why this project?

Java Demo Project provides one small Maven project with examples of many Java language features and commonly used APIs. Instead of testing an IDE with a tiny `HelloWorld.java` file, developers can open a realistic project containing multiple packages, classes, interfaces, inheritance relationships, tests, and modern Java syntax.

It can be used to:

- Learn and demonstrate Java programming from fundamentals to modern language features.
- Test Java support in IntelliJ IDEA, Eclipse, Visual Studio Code, and other Java IDEs or editors.
- Validate Java language servers, compiler integrations, syntax parsers, and code intelligence tools.
- Check code completion, go-to-definition, find references, rename refactoring, formatting, and diagnostics.
- Test Maven project import, dependency resolution, compilation, and JUnit test discovery.
- Exercise debugging, breakpoints, exception handling, and concurrent code execution.

## Requirements

- **JDK 21** (the project uses Java 21 language features)
- **Apache Maven 3.9+**
- Any Java-capable IDE or editor (optional; command-line Maven is sufficient)

## Quick start

### 1. Clone the repository

```bash
git clone https://github.com/OWNER/java-demo-project.git
cd java-demo-project
```

Replace `OWNER` with the GitHub account or organization where the repository is published, such as `gktalk` or your personal GitHub username.

### 2. Build and run tests

```bash
mvn clean test
```

### 3. Run the demonstrations

```bash
mvn exec:java
```

Or open the project in your IDE, import it as a Maven project, select JDK 21, and run `dev.learnjava.Main`.

## Java language features covered

| Category | Concepts demonstrated | Example source |
|---|---|---|
| Java syntax and types | Primitive and reference types, literals, variables, `var`, operators, casting | `BasicsDemo` |
| Control flow | `if` / `else`, switch statements and expressions, `for`, enhanced `for`, `while`, `do-while`, `break`, `continue` | `ControlFlowDemo` |
| Methods | Parameters, return values, overloading, varargs, static methods, recursion | `MethodsDemo` |
| Arrays and strings | Arrays, multidimensional arrays, `String`, `StringBuilder`, text blocks | `ArraysStringsDemo` |
| Object-oriented programming | Classes, objects, constructors, encapsulation, inheritance, overriding, polymorphism, abstract classes, interfaces, default methods | `oop/` |
| Nested classes | Static nested, inner, local, and anonymous classes | `NestedTypesDemo` |
| Generics | Generic classes, type parameters, bounded types, upper and lower bounded wildcards | `GenericsDemo` |
| Collections Framework | `List`, `Set`, `Map`, `Queue`, iterators, comparators | `CollectionsDemo` |
| Functional programming | Lambda expressions, functional interfaces, method references, `Predicate`, `Function`, `Consumer`, `Supplier`, `Optional` | `FunctionalDemo` |
| Stream API | `filter`, `map`, `flatMap`, sorting, grouping, reduction, collectors | `StreamsDemo` |
| Exception handling | Checked and unchecked exceptions, custom exceptions, `try` / `catch` / `finally`, try-with-resources | `ExceptionsDemo` |
| File handling | Java NIO.2, `Path`, `Files`, reading and writing files | `IoDemo` |
| Modern Java | Enums, records, sealed interfaces, record patterns, pattern matching for `switch` | `ModernJavaDemo` |
| Annotations and reflection | Custom runtime annotations, reflection, fields and methods inspection | `ReflectionDemo` |
| Concurrency | `Thread`, `Runnable`, synchronization, `ExecutorService`, `Future`, `CompletableFuture` | `ConcurrencyDemo` |
| Build and testing | Maven, Java compiler configuration, JUnit 5 tests | `pom.xml`, `src/test/` |

## IDE and language-tool testing checklist

Open this repository in your IDE or editor and use it to check:

- [ ] Java 21 syntax highlighting and parsing
- [ ] Code completion and auto-import suggestions
- [ ] Go to declaration / definition
- [ ] Find all references and usages
- [ ] Rename class, method, field, and local variable
- [ ] Formatting and organize imports
- [ ] Compiler errors, warnings, and quick fixes
- [ ] Maven project import and dependency resolution
- [ ] JUnit 5 test discovery and execution
- [ ] Debugger breakpoints, watches, and variable inspection
- [ ] Debugging exceptions and multithreaded code
- [ ] Records, sealed types, pattern matching, lambdas, and streams support

## Project structure

```text
java-demo-project/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/java/dev/learnjava/
    │   ├── Main.java
    │   ├── BasicsDemo.java
    │   ├── ControlFlowDemo.java
    │   ├── MethodsDemo.java
    │   ├── ArraysStringsDemo.java
    │   ├── NestedTypesDemo.java
    │   ├── GenericsDemo.java
    │   ├── CollectionsDemo.java
    │   ├── FunctionalDemo.java
    │   ├── StreamsDemo.java
    │   ├── ExceptionsDemo.java
    │   ├── IoDemo.java
    │   ├── ModernJavaDemo.java
    │   ├── ReflectionDemo.java
    │   ├── ConcurrencyDemo.java
    │   └── oop/
    │       ├── Person.java
    │       ├── Student.java
    │       ├── Shape.java
    │       ├── Circle.java
    │       ├── Describable.java
    │       └── OopDemo.java
    └── test/java/dev/learnjava/
        └── JavaDemoProjectTest.java
```

## Learning exercises

After running the examples, try extending the project:

1. Add a temperature converter and tests for boundary values.
2. Implement a `BankAccount` class with validated deposit and withdrawal methods.
3. Create a generic `Pair<K, V>` record.
4. Count word frequency with a `Map`.
5. Use streams to find the three highest-paid employees and group them by department.
6. Add a custom `InvalidAgeException` and an age validator.
7. Read and write a small CSV file using NIO.2.
8. Execute independent tasks with an executor and collect their results.

## Contributing

Contributions are welcome. You can add focused examples, improve explanations, add tests, or report IDE compatibility issues. Please keep examples self-contained, use clear names, and add or update tests when behavior changes.

## Suggested GitHub repository topics

Add these topics in the repository's **About → Topics** section on GitHub to help people discover the project:

`java` · `java-demo` · `java-examples` · `java-tutorial` · `java-learning` · `java-language` · `ide-testing` · `ide-compatibility` · `maven` · `junit5` · `java-21` · `programming`

**Suggested GitHub repository description:**

> A comprehensive Java demo project for learning Java and testing IDE, editor, compiler, and language-server support. Covers Java 21, OOP, generics, collections, streams, concurrency, Maven, and JUnit 5.

## Author

Created and maintained by **Samiya Khan**.

- GitHub: [@samiyakhandev-sudo](https://github.com/samiyakhandev-sudo)
- Email: [info.gktalk@gmail.com](mailto:info.gktalk@gmail.com)

If you use this repository to test Java support in an IDE, editor, compiler, or language server, consider starring the repository and sharing your feedback.

## License

No license has been added yet. Before publishing as an open-source project, choose and add a license (for example, MIT) that matches how you want others to use, modify, and redistribute the code.
