package com.example.DistributedJobScheduler.scheduler.worker;

public interface TaskQueue {

    void enqueue(Long jobInstanceId);

}
