package com.translate_Idea_2_code;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;

/**
 * PROGRAM 2: CPU-Bound Tasks - Virtual Threads DON'T Help Here!
 * <p>
 * This program performs heavy computations (sorting, calculations).
 * Virtual threads provide NO benefit for CPU-bound tasks because:
 * - The CPU is already fully utilized
 * - No waiting/blocking is involved
 * - Performance is limited by physical CPU cores, not thread count
 * - Virtual threads still need platform threads (carriers) to run on
 * <p>
 * Refactored following SOLID principles:
 * - Reuses TaskRunner from Program 1 (DRY principle)
 * - Clean separation between task logic and execution framework
 * - Easy to swap task implementations
 *
 * @author Vinod Bokare
 * @date 10/18/2025
 */
public class CPUBoundComparison {

    // Number of CPU-intensive tasks to perform
    private static final int NUM_TASKS = 100;

    // Size of data to sort (larger = more CPU work)
    private static final int DATA_SIZE = 50000;

    public static void main(String[] args) {
        System.out.println("=== CPU-Bound Task Comparison ===");
        System.out.println("Performing " + NUM_TASKS + " sorting operations on " + DATA_SIZE + " elements each");
        System.out.println("Your CPU cores: " + Runtime.getRuntime().availableProcessors() + "\n");

        // reusable task runner
        TaskRunner runner = new TaskRunner(NUM_TASKS);
        int cores = Runtime.getRuntime().availableProcessors();

        // Method 1: Platform (Traditional) Threads
        // For CPU-bound work, optimal thread pool size = number of CPU cores
        // More threads won't help - they just compete for CPU time
        runner.execute("PLATFORM THREADS",
                () -> Executors.newFixedThreadPool(cores),
                CPUBoundComparison::performCPUTask);

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Method 2: Virtual Threads (Java 21+)
        // Virtual threads DON'T help with CPU-bound work
        // They still need platform threads (carrier threads) to execute on
        // Performance limited by CPU cores, not thread count
        runner.execute("VIRTUAL THREADS",
                Executors::newVirtualThreadPerTaskExecutor,
                CPUBoundComparison::performCPUTask);

        System.out.println("\n=== Analysis ===");
        System.out.println("Both methods take similar time because:");
        System.out.println("1. CPU-bound work can only run on available CPU cores");
        System.out.println("2. Creating more threads doesn't add more CPU power");
        System.out.println("3. Virtual threads still need platform threads to run on");
        System.out.println("4. Optimal thread count ≈ number of CPU cores for CPU work");
        System.out.println("\nExpected: Both take ~same time (CPU-limited, not thread-limited)");
    }

    /**
     * Performs CPU-intensive computation like:
     * - Complex calculations
     * - Data sorting/processing
     * - Image/video processing
     * - Cryptographic operations
     * - Machine learning inference
     * <p>
     * Key point: This method uses 100% CPU while running - NO waiting/blocking!
     * Thread is actively computing the entire time.
     */
    private static String performCPUTask(int taskId) {
        // Generate test data using ArrayList
        List<Integer> data = generateData(taskId);

        // Heavy CPU work: sort multiple times
        // Sorting is a classic CPU-bound operation
        // Each iteration: shuffle (randomize), then sort
        for (int i = 0; i < 3; i++) {
            Collections.shuffle(data);  // O(n) operation
            Collections.sort(data);     // O(n log n) operation
        }

        // The CPU was working hard the entire time - no blocking!
        return "Sorted " + data.size() + " elements";
    }

    /**
     * Generates pseudo-random data for sorting
     * Uses ArrayList - a common Java collection for sequential data
     *
     * @param taskId Used to seed pseudo-random generation
     * @return List of integers to be sorted
     */
    private static List<Integer> generateData(int taskId) {
        List<Integer> data = new ArrayList<>(DATA_SIZE);
        for (int i = 0; i < DATA_SIZE; i++) {
            // Generate pseudo-random numbers based on taskId
            // Different taskId = different data pattern
            data.add((taskId * 31 + i * 17) % 100000);
        }
        return data;
    }
}

