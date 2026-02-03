package com.example.DistributedJobScheduler.scheduler.worker.queue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import com.example.DistributedJobScheduler.scheduler.worker.TaskQueue;

public class InMemoryTaskQueue implements TaskQueue {

    private final BlockingQueue<Long> queue = new LinkedBlockingQueue<>();

    @Override
    public void enqueue(Long jobInstanceId) {
        queue.offer(jobInstanceId);
    }

    public Long take() throws InterruptedException {
        return queue.take();
    }
}
