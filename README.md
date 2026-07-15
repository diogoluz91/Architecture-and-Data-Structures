# Algorithms and Data Structures

This repository contains the laboratory projects developed for the **Algorithms and Data Structures** course (2023/2024) at the **University of Algarve**.

Throughout these projects, different data structures, algorithms, and problem-solving techniques were implemented in Java, focusing on efficiency, algorithm analysis, and object-oriented programming.

---

## Technologies

- Java
- Object-Oriented Programming (OOP)
- JUnit
- Java Collections
- Iterators
- Recursion
- Algorithm Analysis

---

# Labs

## Lab 1 – Abstract Data Types

The first project introduces the implementation of custom **Abstract Data Types (ADT)** in Java.

The project simulates a programming contest submission system similar to **Mooshak**, where each submission stores information such as the team, problem, programming language, score, result, and submission state.

### Main topics

- Abstract Data Types
- File reading and writing (.tsv)
- Data parsing
- Object comparison
- Sorting collections
- Filtering data
- Statistics generation

### Main classes

- `Submission`
- `SubmissionUtils`
- `State`
- `Result`

### Features

- Parse submissions from TSV files
- Save submissions to files
- Update submission scores
- Sort submissions
- Filter by problem
- Search submissions
- Generate problem statistics
- Retrieve best submissions per team

---

## Lab 2 – Collections

This project focuses on implementing custom data structures without using Java's built-in collections.

### Part A – QueueArray

A fixed-size queue implemented using arrays.

Features:

- Enqueue
- Dequeue
- Peek
- Iterator support
- Shallow copy
- Generic implementation

### Part B – StingyList

Implementation of an XOR Linked List (Stingy List), where each node stores only one combined pointer instead of separate previous and next references.

Features:

- Add and remove elements
- Insert at any position
- Remove at any position
- Reverse in **O(1)**
- Bidirectional traversal
- Iterator support
- Memory-efficient implementation

### Concepts

- Arrays
- Linked Lists
- XOR Linked Lists
- Iterators
- Generic Programming
- Time Complexity Analysis

---

## Lab 3 – Sorting and Advanced Data Structures

The third project is divided into two independent parts.

### Part A – RecursiveStringSort

Development of a custom recursive sorting algorithm specialized for strings.

Instead of comparing strings directly, the algorithm recursively distributes strings into buckets based on their characters.

Features:

- Recursive bucket sorting
- Insertion Sort optimization for small datasets
- Dynamic bucket creation
- Performance analysis
- Time complexity evaluation
- Memory usage analysis

### Part B – Rope (Cordel)

Implementation of an immutable **Rope** data structure for efficient manipulation of large strings.

Features:

- Fast concatenation
- Character lookup
- Split operation
- Insert text
- Delete text
- Tree traversal
- Iterator
- Efficient substring operations

### Concepts

- Recursive algorithms
- Divide and conquer
- Trees
- Immutable data structures
- Iterators
- Performance analysis

---

## Lab 4 – TualgTok

Implementation of a custom **Cuckoo Hash Table**, inspired by the data structures used in modern recommendation systems.

The project simulates part of a recommendation system capable of storing sparse data efficiently.

### Features

- Cuckoo Hashing
- Automatic resizing
- Collision handling
- Key lookup
- Deletion
- Load factor calculation
- Iterator support
- Hash function analysis
- Swap logging
- Automatic forgetting mechanism using timestamps

### Concepts

- Hash Tables
- Cuckoo Hashing
- Sparse data
- Collision resolution
- Dynamic resizing
- Hash function evaluation

---

# Learning Objectives

These projects helped develop practical knowledge of:

- Object-Oriented Programming
- Abstract Data Types
- Custom Collections
- Trees
- Hash Tables
- Sorting Algorithms
- Recursion
- Iterators
- File Processing
- Algorithm Design
- Time and Space Complexity Analysis

---

# Repository Structure

```
Lab1/
├── Submission.java
├── SubmissionUtils.java
├── Main.java
├── State.java
├── Result.java

Lab2/
├── QueueArray.java
├── Utils/TimeAnalysisUtils.java
├── Collections/ 
    ├──StingyList.java
    ├──UNode.java
    ├──UnsafeHelper.java

Lab3/
├── Sorting/
    ├── RecursiveStringSort.java
    ├── main.java
    ├── Sort.java
├── Collections/ Cordel.java
├── Utils/TimeAnalysisUtils.java

Lab4/
├── tables/tests/
    ├──ForgettingCuckooHashTable.java
    ├──ISymbolTable.java
├── Utils/TimeAnalysisUtils.java
```

---
# Notes

Lab4 is incomplete due to lack of time. There may be some errors in Lab 1, 2 and 3, but nothing major.

---
# Course

**Algorithms and Data Structures**

University of Algarve (UAlg)

Academic Year: **2023/2024**

---

# Author

**Diogo Luz**

- GitHub: https://github.com/diogoluz91
- LinkedIn: https://www.linkedin.com/in/dluz91/

---

# License

This repository contains academic projects developed for educational purposes.