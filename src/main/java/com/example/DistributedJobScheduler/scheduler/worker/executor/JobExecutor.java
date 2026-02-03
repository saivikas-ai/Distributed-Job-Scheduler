package com.example.DistributedJobScheduler.scheduler.worker.executor;

// import com.example.DistributedJobScheduler.core.domain.JobDefinition;
import com.example.DistributedJobScheduler.scheduler.core.domain.entity.JobDefinition;

public interface JobExecutor {
    void execute(JobDefinition jobDefinition);

}
