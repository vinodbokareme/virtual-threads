# Virtual Threads Performance Comparison

A Java 21+ project demonstrating the performance differences between traditional platform threads and virtual threads for different types of workloads.

##  Project Overview

This project contains practical examples that showcase when virtual threads excel (I/O-bound tasks) and when they don't provide benefits (CPU-bound tasks). It's designed to help developers understand the real-world performance characteristics of Java's virtual threads feature.

##  What You'll Learn

- **When to use virtual threads**: Perfect for I/O-heavy applications (REST APIs, database operations, file processing)
- **When NOT to use virtual threads**: CPU-intensive tasks don't benefit and may perform similarly to platform threads
- **Performance metrics**: Real timing comparisons between thread types
- **Best practices**: Optimal thread pool sizing for different workload types

##  Features

### I/O-Bound Task Comparison (`IOBoundComparison.java`)
- Simulates 1,000 API calls with 100ms delay each
- Compares platform threads (limited pool) vs virtual threads (unlimited)
- **Expected Result**: Virtual threads ~20x faster (100ms vs 2000ms)

### CPU-Bound Task Comparison (`CPUBoundComparison.java`)
- Performs 100 heavy sorting operations on 50,000 elements
- Shows that virtual threads don't help with CPU-intensive work
- **Expected Result**: Both methods take similar time (CPU-limited)

### Reusable Framework
- `TaskRunner`: Handles timing, execution, and result collection
- `TaskFunction`: Pluggable interface for different task types
- Clean separation of concerns following SOLID principles

##  Project Structure

```
src/main/java/com/translate_Idea_2_code/
├── IOBoundComparison.java      # I/O-bound performance demo
├── CPUBoundComparison.java     # CPU-bound performance demo
├── TaskRunner.java             # Reusable task execution framework
├── TaskFunction.java           # Functional interface for tasks
└── Main.java                   # Basic main class
```

## 🛠️ Prerequisites

- **Java 21 or higher** (required for virtual threads)
- Maven (for dependency management)
- Any IDE that supports Java 21+ (IntelliJ IDEA, Eclipse, VS Code)

## 🏃‍♂️ How to Run

### Option 1: Run Individual Comparisons

```bash
# Compile the project
mvn compile

# Run I/O-bound comparison
mvn exec:java -Dexec.mainClass="com.translate_Idea_2_code.IOBoundComparison"

# Run CPU-bound comparison
mvn exec:java -Dexec.mainClass="com.translate_Idea_2_code.CPUBoundComparison"
```

### Option 2: Using Your IDE

1. Open the project in your IDE
2. Right-click on `IOBoundComparison.java` → Run
3. Right-click on `CPUBoundComparison.java` → Run

### Option 3: Command Line (after compilation)

```bash
cd target/classes
java com.translate_Idea_2_code.IOBoundComparison
java com.translate_Idea_2_code.CPUBoundComparison
```

##  Sample Output

### I/O-Bound Tasks (Virtual Threads Win!)
```
=== I/O-Bound Task Comparison ===
Simulating 1000 API calls with 100ms delay each

--- Running with PLATFORM THREADS ---
Completed: 1000 tasks
Time taken: 2003 ms

--- Running with VIRTUAL THREADS ---
Completed: 1000 tasks
Time taken: 105 ms

Expected: Platform ~2000ms, Virtual ~100ms (20x faster!)
```

### CPU-Bound Tasks (No Difference)
```
=== CPU-Bound Task Comparison ===
Performing 100 sorting operations on 50000 elements each
Your CPU cores: 8

--- Running with PLATFORM THREADS ---
Completed: 100 tasks
Time taken: 1247 ms

--- Running with VIRTUAL THREADS ---
Completed: 100 tasks
Time taken: 1251 ms

Expected: Both take ~same time (CPU-limited, not thread-limited)
```

##  Key Concepts Explained

### Virtual Threads vs Platform Threads

| Aspect | Platform Threads | Virtual Threads |
|--------|------------------|-----------------|
| **Memory Usage** | ~2MB per thread | ~Few KB per thread |
| **Creation Cost** | Expensive (OS-level) | Cheap (JVM-level) |
| **Max Count** | Thousands | Millions |
| **Best For** | CPU-bound tasks | I/O-bound tasks |
| **Blocking Behavior** | Blocks OS thread | Parks virtually |

### When to Use Virtual Threads

**Perfect for:**
- REST API calls
- Database operations
- File I/O
- Network requests
- Any task that involves waiting

**Not helpful for:**
- Mathematical calculations
- Data processing
- Image/video processing
- Machine learning inference
- Pure CPU work

##  Customization

You can easily modify the examples:

```java
// In IOBoundComparison.java
private static final int NUM_TASKS = 1000;      // Number of simulated API calls
private static final int IO_DELAY_MS = 100;     // Delay per API call

// In CPUBoundComparison.java
private static final int NUM_TASKS = 100;       // Number of sorting operations
private static final int DATA_SIZE = 50000;     // Elements to sort
```

## Architecture Highlights

### Design Patterns Used
- **Strategy Pattern**: Pluggable executors (platform vs virtual)
- **Template Method**: Common execution flow in TaskRunner
- **Functional Interface**: TaskFunction for different workloads

### SOLID Principles Applied
- **Single Responsibility**: Each class has one clear purpose
- **Open/Closed**: Easy to add new task types without changing TaskRunner
- **Dependency Inversion**: TaskRunner depends on abstractions, not concrete implementations

## Contributing

Feel free to experiment with:
- Different I/O delay times
- Various CPU workload types
- Additional thread pool configurations
- New task implementations

##  Further Reading

- [JEP 444: Virtual Threads](https://openjdk.org/jeps/444)
- [Java Virtual Threads Documentation](https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html)
- [Project Loom](https://openjdk.org/projects/loom/)

##  License

This project is for educational purposes. Feel free to use and modify as needed.

---

**Author**: Vinod Bokare  
**Date**: October 18, 2025  
**Java Version**: 21+
