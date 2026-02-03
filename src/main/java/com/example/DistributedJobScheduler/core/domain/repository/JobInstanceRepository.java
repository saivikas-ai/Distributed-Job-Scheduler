package com.example.DistributedJobScheduler.core.domain.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.DistributedJobScheduler.core.domain.entity.JobInstance;

import io.lettuce.core.dynamic.annotation.Param;

public interface JobInstanceRepository extends JpaRepository<JobInstance, Long> {

    @Query("""
                select Ji from JobInstance ji
                where ji.state='PENDING'
                    AND ji.scheduledTime <= CURRENT_TIMESTAMP
                    ORDER BY ji.scheduledTime ASC
            """)
    List<JobInstance> findReadyJobs(Pageable pageable);

    @Modifying
    @Query("""
              UPDATE JobInstance ji
            SET ji.state = com.example.scheduler.core.domain.JobState.CLAIMED,
                ji.claimedBy = :schedulerId
            WHERE ji.id = :id
              AND ji.state = com.example.scheduler.core.domain.JobState.PENDING
              AND ji.version = :version
                """)
    int claimJob(@Param("id") Long id, @Param("version") int version, @Param("schedulerId") String schedulerId);

    @Modifying
    @Query("""
                UPDATE JobInstance ji
                SET ji.state = com.example.scheduler.core.domain.JobState.RUNNING,
                    ji.startedAt = CURRENT_TIMESTAMP
                WHERE ji.id = :id
                  AND ji.state = com.example.scheduler.core.domain.JobState.CLAIMED
            """)
    int markRunning(@Param("id") Long id);

    @Modifying
    @Query("""
                UPDATE JobInstance ji
                SET ji.state = com.example.scheduler.core.domain.JobState.SUCCESS,
                    ji.finishedAt = CURRENT_TIMESTAMP
                WHERE ji.id = :id
            """)
    int markSuccess(@Param("id") Long id);

    @Modifying
    @Query("""
                UPDATE JobInstance ji
                SET ji.state = com.example.scheduler.core.domain.JobState.FAILED,
                    ji.retryCount = ji.retryCount + 1,
                    ji.finishedAt = CURRENT_TIMESTAMP
                WHERE ji.id = :id
            """)
    int markFailed(@Param("id") Long id);

}
