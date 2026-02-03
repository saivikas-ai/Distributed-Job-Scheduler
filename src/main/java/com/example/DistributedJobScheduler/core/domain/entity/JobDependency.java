package com.example.DistributedJobScheduler.core.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "job_dependency")
public class JobDependency {

    private Long parentId;

    private Long childId;

}