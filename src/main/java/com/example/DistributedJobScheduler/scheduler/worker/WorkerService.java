package com.example.DistributedJobScheduler.scheduler.worker;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.DistributedJobScheduler.core.domain.entity.JobDefinition;
import com.example.DistributedJobScheduler.core.domain.entity.JobInstance;
import com.example.DistributedJobScheduler.core.domain.repository.JobDefinitionRepository;
import com.example.DistributedJobScheduler.core.domain.repository.JobInstanceRepository;
import com.example.DistributedJobScheduler.scheduler.worker.executor.JobExecutor;
import com.example.DistributedJobScheduler.scheduler.worker.queue.InMemoryTaskQueue;
// import com.example.DistributedJobScheduler.core.domain.repository.JobDefinitionRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkerService {

    private final InMemoryTaskQueue taskQueue;
    private final JobInstanceRepository jobInstanceRepository;
    private final JobDefinitionRepository jobDefinitionRepository;
    private final JobExecutor jobExecutor;

    @PostConstruct
    public void start() {
        Thread workerThread = new Thread(this::workerLoop);
        workerThread.setDaemon(true);
        workerThread.start();
    }

    private void workerLoop() {
        log.info("Worker started");
        while (true) {
            try {
                Long jobInstanceId = taskQueue.take();
                process(jobInstanceId);
            } catch (Exception e) {
                log.error("Worker loop error", e);
            }
        }
    }

    @Transactional
    public void process(Long jobInstanceId) {

        JobInstance jobInstance = jobInstanceRepository.findById(jobInstanceId)
                .orElseThrow();

        // Safety check
        if (jobInstance.getState() != JobState.CLAIMED) {
            log.warn("Skipping job {} as state is {}", jobInstanceId, jobInstance.getState());
            return;
        }

        jobInstanceRepository.markRunning(jobInstanceId);

        try {
            JobDefinition jobDefinition = jobDefinitionRepository.findById(jobInstance.getJobId())
                    .orElseThrow();

            jobExecutor.execute(jobDefinition);

            jobInstanceRepository.markSuccess(jobInstanceId);
            log.info("JobInstance {} SUCCESS", jobInstanceId);

        } catch (Exception ex) {
            log.error("JobInstance {} FAILED", jobInstanceId, ex);
            jobInstanceRepository.markFailed(jobInstanceId);
        }
    }
}
