package com.example.DistributedJobScheduler.scheduler.worker.executor;

import com.example.DistributedJobScheduler.scheduler.core.domain.entity.JobDefinition;

public class HttpJobExecutor implements JobExecutor {

    @Override
    public void execute(JobDefinition jobDefinition) {
        System.out.println("Executing HTTP job: " + jobDefinition.getName());
    }

}
