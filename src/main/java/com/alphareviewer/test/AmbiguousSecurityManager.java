package com.alphareviewer.test;

/**
 * A security manager with ambiguous intent to trigger a "Clarification" request.
 * This looks like a critical bypass if used in production, but its purpose is unclear.
 */
public class AmbiguousSecurityManager {

    /**
     * Executes a task with security parameters.
     * 
     * @param taskId The task ID
     * @param bypassSecurityCheck A flag that skips all internal validation.
     *                             Is this for testing? For internal system calls?
     *                             Leaving this as a critical concern if used in production.
     */
    public void executeTask(String taskId, boolean bypassSecurityCheck) {
        if (bypassSecurityCheck) {
            // CRITICAL: This bypasses all authentication and authorization logic.
            // Why is this here? Should it be restricted to certain environments?
            performPrivilegedOperation(taskId);
        } else {
            validateAndExecute(taskId);
        }
    }

    private void performPrivilegedOperation(String taskId) {
        System.out.println("Executing privileged operation: " + taskId);
    }

    private void validateAndExecute(String taskId) {
        System.out.println("Validating and executing: " + taskId);
    }
}
