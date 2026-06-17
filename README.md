# Week 1 - Advanced Java & Core Foundations

## Overview

This project contains solutions for **Week 1 Advanced Java & Core Foundations** labs. The implementation focuses on industry-oriented Java concepts including:

* Generics
* Collections Framework
* Comparator chaining
* Exception handling
* Exception chaining
* Resource management
* Unit testing

The project is divided into two main laboratory sections:

1. **Lab 1.1 - Generics & Collections Framework**
2. **Lab 1.2 - Exception Handling Strategies**

---

# Lab 1.1 – Generics & Collections Framework

## Exercise 1.1 – Generic Warehouse Store

### Objective

Implement a type-safe inventory management system using Java Generics.

### Features

* Generic warehouse implementation using:

```java
WarehouseStore<T extends Product>
```

* Store products in an internal List.
* Add products.
* Remove products by ID.
* Search products by category.
* Compile-time type safety.

### Implemented Methods

```java
addItem(T item)
removeItem(String id)
findByCategory(String category)
getItems()
```

### Generic Constraint Validation

The warehouse only accepts objects extending Product.

Valid:

```java
WarehouseStore<Product>
WarehouseStore<ElectronicProduct>
WarehouseStore<BookProduct>
```

Invalid:

```java
WarehouseStore<String>
WarehouseStore<Integer>
```

These produce compile-time errors.

---

## Exercise 1.2 – Collections Comparison

### Objective

Compare common Java collection implementations using 1,000 product SKUs.

### Collections Evaluated

* ArrayList
* LinkedList
* HashSet
* TreeSet

### Operations Benchmarked

* Insertion
* Lookup
* Iteration

### Findings

| Collection | Insertion | Lookup    | Iteration | Ordering |
| ---------- | --------- | --------- | --------- | -------- |
| ArrayList  | Fast      | Fast      | Very Fast | No       |
| LinkedList | Moderate  | Slow      | Moderate  | No       |
| HashSet    | Very Fast | Very Fast | Fast      | No       |
| TreeSet    | Moderate  | Fast      | Fast      | Yes      |

### Recommended Structure

For a "Recently Viewed Products" feature:

**ArrayList** was selected because:

* Maintains insertion order.
* Supports efficient sequential iteration.
* Simple implementation.
* Appropriate for relatively small viewing histories.

---

## Exercise 1.3 – Custom Comparator Chain

### Objective

Create a multi-field comparator using Java functional style.

### Comparator Logic

Sort products by:

1. Category (Ascending)
2. Price (Descending)

### Implementation

```java
Comparator.comparing(Product::getCategory)
          .thenComparing(Product::getPrice, Comparator.reverseOrder());
```

### Edge Cases Tested

* Same category
* Different categories
* Null category
* Null price
* Equal prices

### Result

Products are consistently ordered according to business requirements.

---

# Lab 1.2 – Exception Handling Strategies

## Exercise 1.4 – Custom Exception Hierarchy

### Objective

Design a banking transaction exception hierarchy.

### Exception Structure

```text
TransactionException
├── InsufficientFundsException
└── FraudDetectedException
```

### Features

* Checked exceptions.
* Error code support.
* Detailed exception messages.
* Transfer validation.

### Example Error Message

```text
[INS-001] Insufficient funds for transfer.
```

---

## Exercise 1.5 – Exception Chaining & Logging

### Objective

Preserve root causes during database failures.

### Implementation

Low-level exceptions are wrapped inside higher-level exceptions.

Example:

```java
SQLException
    ↓
DataAccessException
```

### Logging

Implemented using:

* SLF4J
* Logback
* MDC Transaction ID

### Verification

Unit tests confirm:

```java
exception.getCause()
```

returns the original SQLException.

---

## Exercise 1.6 – Resource Management

### Objective

Process transaction files safely using try-with-resources.

### Features

* BufferedReader file processing.
* Automatic resource cleanup.
* Malformed record collection.
* Failure reporting.

### Workflow

1. Open CSV file.
2. Read line by line.
3. Parse transaction.
4. Collect malformed records.
5. Continue processing without interruption.
6. Generate summary report.

### Example Summary

```text
Processed: 950
Failed: 50
```

Malformed records are written to a separate output file.

---

# Testing

Unit tests were implemented for:

* WarehouseStore operations
* Generic type constraints
* Comparator ordering
* Exception hierarchy
* Exception chaining
* Resource processing

---

# Technologies Used

* Java 21
* Maven
* JUnit 5
* SLF4J
* Logback
* Java Collections Framework

---

# Learning Outcomes

After completing this project, the following concepts were reinforced:

* Generic programming
* Type safety
* Collections performance analysis
* Comparator chaining
* Custom exception hierarchies
* Exception chaining
* Structured logging
* Resource management
* Unit testing best practices

---

# Author

Advanced Java Laboratory Exercises – Week 1
