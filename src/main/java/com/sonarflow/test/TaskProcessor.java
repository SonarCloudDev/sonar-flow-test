package com.sonarflow.test;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.logging.Logger;

public class TaskProcessor {

    private static final Logger LOG = Logger.getLogger(TaskProcessor.class.getName());
    private final BlockingQueue<Task> queue = new LinkedBlockingQueue<>();
    private volatile boolean running = true;

    public void submit(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        queue.offer(task);
        LOG.info("Task submitted: " + task.getId());
    }

    public void processNext() {
        Task task = queue.poll();
        if (task != null) {
            LOG.info("Processing task: " + task.getId());
            task.execute();
            LOG.info("Task completed: " + task.getId());
        }
    }

    public void shutdown() {
        running = false;
        LOG.info("TaskProcessor shutting down");
    }

    public boolean isRunning() {
        return running;
    }

    public int queueSize() {
        return queue.size();
    }
}
