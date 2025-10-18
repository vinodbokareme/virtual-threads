package com.translate_Idea_2_code;

/**
 * TaskFunction - Functional Interface for Task Logic
 * <p>
 * Lets you plug in any kind of task (I/O, CPU, etc.) to the TaskRunner.
 * This makes it easy to try out different types of work without changing the runner code.
 * <p>
 * (Think of it as a way to swap out the work being done, while keeping the rest of the framework the same.)
 *
 * @author Vinod Bokare
 * @date 10/18/2025
 */
@FunctionalInterface
interface TaskFunction {
    /**
     * Runs a single task and returns its result.
     *
     * @param taskId The unique number for this task
     * @return The result string for this task
     */
    String execute(int taskId);
}
