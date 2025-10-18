package com.translate_Idea_2_code;

import java.util.concurrent.Executors;

/**
 * PROGRAM 1: I/O-Bound Tasks - Where Virtual Threads Shine!
 * <p>
 * This example pretends to fetch data from lots of APIs or databases.
 * Virtual threads are a great fit for I/O-heavy work because:
 * - You can run thousands or even millions at once
 * - They don't tie up real OS threads while waiting for I/O
 * - Each thread uses very little memory
 * <p>
 * Some design notes:
 * - Each class does one main job (easy to follow)
 * - You can add new task types without changing the runner
 * - The runner uses abstractions (Supplier, TaskFunction) so it's flexible
 * - All the shared logic is in TaskRunner, so there's no copy-paste code
 *
 * @author Vinod Bokare
 * @date 10/18/2025
 */
public class IOBoundComparison {

    // How many fake API calls to make
    private static final int NUM_TASKS = 1000;

    // How long each fake API call should "wait" (in milliseconds)
    private static final int IO_DELAY_MS = 100;

    public static void main(String[] args) {
        System.out.println("=== I/O-Bound Task Comparison ===");
        System.out.println("Simulating " + NUM_TASKS + " API calls with " + IO_DELAY_MS + "ms delay each\n");

        // Set up the reusable task runner
        TaskRunner runner = new TaskRunner(NUM_TASKS);

        // Method 1: Platform (Traditional) Threads
        // We'll use 50 threads here because each one is a real OS thread (and those are expensive!)
        // If you try to make too many, you'll run out of resources fast.
        runner.execute("PLATFORM THREADS",
                () -> Executors.newFixedThreadPool(50),
                IOBoundComparison::simulateIOOperation);

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Method 2: Virtual Threads (Java 21+)
        // These are super lightweight and managed by the JVM.
        // You can easily create thousands or millions, which is perfect for I/O tasks that spend most of their time waiting.
        runner.execute("VIRTUAL THREADS",
                Executors::newVirtualThreadPerTaskExecutor,
                IOBoundComparison::simulateIOOperation);

        System.out.println("\n=== Analysis ===");
        System.out.println("Virtual threads are MUCH faster for I/O-bound tasks because:");
        System.out.println("1. They don't block expensive OS threads while waiting");
        System.out.println("2. You can create millions of them without running out of memory");
        System.out.println("3. They're scheduled efficiently by the JVM, not the OS");
        System.out.println("\nExpected: Platform ~2000ms, Virtual ~100ms (20x faster!)");
    }

    /**
     * Pretends to do something slow, like:
     * - Fetching data from a REST API
     * - Reading from a database
     * - Reading from a file
     * - Waiting for a network response
     * <p>
     * The important thing: the thread is just waiting (not using the CPU).
     */
    private static String simulateIOOperation(int taskId) {
        try {
            // This is where we "wait" for I/O (like network or disk)
            // Thread.sleep is just a stand-in for real waiting
            Thread.sleep(IO_DELAY_MS);

            // Pretend we got a response and processed it
            return "Data from API call #" + taskId;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Failed: " + taskId;
        }
    }
}

