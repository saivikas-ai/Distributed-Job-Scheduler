package com.example.DistributedJobScheduler.scheduler;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.DistributedJobScheduler.scheduler.core.domain.entity.JobInstance;
import com.example.DistributedJobScheduler.scheduler.core.domain.repository.JobInstanceRepository;
import com.example.DistributedJobScheduler.scheduler.worker.TaskQueue;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class SchedulerService {
    private final JobInstanceRepository jobInstanceRepository;
    private final TaskQueue taskQueue;

    @Value("${scheduler.batch-size}")
    private int batchSize;

    @Value("${scheduler.poll-interval-ms}")
    private long pollIntervalMs;

    private final String schedulerId = UUID.randomUUID().toString();

    @Scheduled(fixedDelayString = "${scheduler.poll-interval-ms}")
    @Transactional
    public void schedule() {
        log.debug("scheduler {} polling for READY jobs", schedulerId);
        List<JobInstance> candidates = jobInstanceRepository.findReadyJobs(PageRequest.of(0, batchSize));

        for (JobInstance job : candidates) {
            if (tryClaim(job)) {
                taskQueue.enqueue(job.getId());
                log.info("JobInstance {} claimed by {}", job.getId(), schedulerId);
            }
        }
    }

    private boolean tryClaim(JobInstance job) {
        int updated = jobInstanceRepository.claimJob(
                job.getId(),
                job.getVersion(),
                schedulerId);
        return updated == 1;
    }
}
