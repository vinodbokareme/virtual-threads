package com.translate_Idea_2_code;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * TaskRunner - No More Copy-Paste Code!
 * <p>
 * This class takes care of running tasks, timing them, and collecting results.
 * All the shared logic is here, so you don't have to repeat yourself for each method.
 * <p>
 * Why this is nice:
 * - You only write the logic once, and use it everywhere
 * - Results are always shown the same way
 * - Easy to update or test
 * - Cuts down on boilerplate code
 *
 * @author Vinod Bokare
 * @date 10/18/2025
 */
public class TaskRunner {
    private final int numTasks;

    public TaskRunner(int numTasks) {
        this.numTasks = numTasks;
    }

    /**
     * The main logic for running any kind of task, with any kind of thread pool.
     * <p>
     * This is a good example of the Strategy Pattern:
     * - The way we run tasks stays the same
     * - We can swap out the executor (platform or virtual)
     * - We can swap out the task (I/O or CPU)
     *
     * @param name            A label for the thread type (for printing)
     * @param executorFactory Supplies the right kind of executor (platform/virtual)
     * @param task            The work to do (I/O-bound or CPU-bound)
     */
    public void execute(String name,
                        Supplier<ExecutorService> executorFactory,
                        TaskFunction task) {

        System.out.println("--- Running with " + name + " ---");

        // Thread-safe map for storing results
        Map<Integer, String> results = new ConcurrentHashMap<>();

        // Let the caller decide which executor to use
        ExecutorService executor = executorFactory.get();

        // Start the timer
        Instant start = Instant.now();

        // Submit all the tasks
        for (int i = 0; i < numTasks; i++) {
            final int taskId = i;
            executor.submit(() -> results.put(taskId, task.execute(taskId)));
        }

        // Wait for everything to finish
        shutdown(executor);

        // How long did it take?
        long durationMs = Duration.between(start, Instant.now()).toMillis();

        // Show the results
        System.out.println("Completed: " + results.size() + " tasks");
        System.out.println("Time taken: " + durationMs + " ms");
    }

    /**
     * Shuts down the executor and waits for all tasks to finish.
     * <p>
     * The usual pattern is:
     * 1. shutdown() - stop taking new tasks
     * 2. awaitTermination() - wait for the running tasks to finish
     */
    private void shutdown(ExecutorService executor) {
        executor.shutdown();
        try {
            executor.awaitTermination(2, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
