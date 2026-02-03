package com.example.DistributedJobScheduler.core.domain.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.DistributedJobScheduler.common.ExecutionType;
import com.example.DistributedJobScheduler.common.OnParentFailurePolicy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "job_definition")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long Id;

    private String name;

    private String cronExpression;

    private ExecutionType exectionType;

    @Column(columnDefinition = "json")
    private String payload;

    @Column(columnDefinition = "json")
    private String retryPolicy;

    @Enumerated(EnumType.STRING)
    private OnParentFailurePolicy onParentFailure;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

}
