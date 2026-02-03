package com.example.DistributedJobScheduler.core.domain.entity;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import com.example.DistributedJobScheduler.common.JobState;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "job_instance", indexes = { @Index(name = "idx_ready_jobs", columnList = "state,scheduledTime") })
public class JobInstance {

    private Long id;
    private Long jobId;
    private Instant scheduledTime;
    @Enumerated(EnumType.STRING)
    private JobState state = JobState.PENDING;

    private int retryCount;
    private int maxRetries;
    @Version
    private int version;

    private String cliamedBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

}
